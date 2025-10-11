package com.miostore.order.service;

import com.miostore.address.entity.Address;
import com.miostore.address.repository.AddressRepository;
import com.miostore.address.util.AddressCloneUtil;
import com.miostore.auth.SessionService;
import com.miostore.order.entity.Cart;
import com.miostore.cart.repository.CartRepository;
import com.miostore.cart.service.CartService;
import com.miostore.order.dto.OrderDTO;
import com.miostore.order.entity.*;
import com.miostore.order.mapper.OrderMapper;
import com.miostore.order.repository.OrderRepository;
import com.miostore.order.repository.OrderSequenceRepository;
import com.miostore.order.util.OfferCloneUtil;
import com.miostore.user.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class OrderService {

    private static final double DELIVERY_FEE = 40.0;
    private static final String PREFIX = "MIO";
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyMMdd");

    private final OrderSequenceRepository sequenceRepository;
    private final CartRepository cartRepository;
    private final OrderRepository orderRepository;
    private final SessionService sessionService;
    private final AddressRepository addressRepository;
    private final CartService cartService;

    /**
     * ✅ Creates an Order from the current user's cart
     */
    @Transactional
    public OrderDTO createOrderFromCart(String paymentMethod) {
        // ✅ Step 1: Fetch and validate cart
        Cart cart = cartService.getCart();
        validateCartBeforeOrder(cart);

        // ✅ Step 2: Clone shipping address
        Address original = cart.getShippingAddress();
        Address clonedAddress = addressRepository.save(AddressCloneUtil.cloneForOrder(original, cart.getUser()));

        // ✅ Step 3: Calculate totals
        double subtotal = cart.getItems().stream()
                .mapToDouble(i -> i.getPrice() * i.getQuantity())
                .sum();

        double total = subtotal + DELIVERY_FEE;

        // ✅ Step 4: Prepare order items
        List<OrderItem> orderItems = OrderMapper.mapToOrderItems(cart.getItems());
        Order order = Order.builder()
                .user(cart.getUser())
                .shippingAddress(clonedAddress)
                .items(orderItems)
                .subTotal(subtotal)
                .shippingCost(DELIVERY_FEE)
                .totalAmount(total)
                .paymentMethod(paymentMethod)
                .paymentStatus(paymentMethod.equalsIgnoreCase("COD") ? "Pending" : "Paid")
                .orderStatus("Confirmed")
                .createdAt(LocalDateTime.now())
                .build();

        orderItems.forEach(i -> i.setOrder(order));

        // ✅ Step 5: Capture offer snapshot (if applied)
        if (cart.getAppliedOffer() != null) {
            order.setAppliedOffer(OfferCloneUtil.cloneFromOffer(cart.getAppliedOffer()));
        }

        // ✅ Step 6: Persist order
        Order savedOrder = generateAndSaveOrder(order, total);

        // ✅ Step 7: Clear cart post order
        cartRepository.delete(cart);

        return OrderMapper.toOrderDTO(savedOrder);
    }


    /**
     * ✅ Returns all orders for a user
     */
    public List<OrderDTO> getOrdersByUser(User user) {
        return orderRepository.findByUserOrderByCreatedAtDesc(user)
                .stream()
                .map(OrderMapper::toOrderDTO)
                .toList();
    }

    /**
     * ✅ Generate a daily sequence-based order code and persist safely.
     * Thread-safe using DB atomic updates instead of app-level locks.
     */
    @Transactional
    public Order generateAndSaveOrder(Order order, Double totalAmount) {
        LocalDate today = LocalDate.now();

        // Try to increment existing counter
        int updated = sequenceRepository.incrementCounter(today);

        int counterValue;
        if (updated == 0) {
            // If no record exists, create a new one for today
            OrderSequence seq = new OrderSequence();
            seq.setSeqDate(today);
            seq.setCurrentValue(1);
            sequenceRepository.save(seq);
            counterValue = 1;
        } else {
            // Fetch updated counter after increment
            OrderSequence seq = sequenceRepository.findById(today)
                    .orElseThrow(() -> new IllegalStateException("Sequence not found after update"));
            counterValue = seq.getCurrentValue();
        }

        // Build unique order code
        String datePart = today.format(DATE_FORMATTER);
        String counterPart = String.format("%04d", counterValue);
        String orderCode = String.format("%s-%s-%s", PREFIX, datePart, counterPart);

        order.setCode(orderCode);
        order.setTotalAmount(totalAmount);

        return orderRepository.save(order);
    }


    private void validateCartBeforeOrder(Cart cart) {
        if (cart == null) {
            throw new IllegalStateException("Cart not found");
        }

        if (cart.getShippingAddress() == null) {
            throw new IllegalStateException("Shipping address is required to place an order");
        }

        if (cart.getItems() == null || cart.getItems().isEmpty()) {
            throw new IllegalStateException("Cart has no items — cannot place an order");
        }


        if (cart.getUser() == null) {
            throw new IllegalStateException("User information missing — cannot place order");
        }
    }

}
