package com.miostore.order.service;

import com.miostore.address.entity.Address;
import com.miostore.address.repository.AddressRepository;
import com.miostore.address.util.AddressCloneUtil;
import com.miostore.auth.SessionService;
import com.miostore.calculation.service.DefaultPriceCalculationService;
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

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private static final BigDecimal DELIVERY_FEE = BigDecimal.valueOf(40);
    private static final String PREFIX = "MIO";
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyMMdd");

    private final OrderSequenceRepository sequenceRepository;
    private final CartRepository cartRepository;
    private final OrderRepository orderRepository;
    private final AddressRepository addressRepository;
    private final SessionService sessionService;
    private final CartService cartService;
    private final DefaultPriceCalculationService priceCalculationService;

    /**
     * ✅ Creates an order from the logged-in user's cart.
     * Optimized to reuse calculation service and minimize DB hits.
     */
    @Transactional
    public OrderDTO createOrderFromCart(String paymentMethod) {
        // Step 1️⃣: Fetch cart (already optimized in CartService)
        Cart cart = cartService.getCart();
        validateCartBeforeOrder(cart);

        // Step 2️⃣: Ensure latest prices (coupon, delivery, taxes, etc.)
        // This avoids using stale subtotal or discounts before order
        cart = priceCalculationService.calculatePrices(cart);

        // Step 3️⃣: Clone address for immutable order reference
        Address originalAddress = cart.getShippingAddress();
        Address clonedAddress = addressRepository.save(
                AddressCloneUtil.cloneForOrder(originalAddress, cart.getUser())
        );

        // Step 4️⃣: Map items to OrderItems (in-memory, no extra DB call)
        List<OrderItem> orderItems = OrderMapper.mapToOrderItems(cart.getItems());
        orderItems.forEach(item -> item.setOrder(null)); // detach for new order persistence

        // Step 5️⃣: Create Order entity
        Order order = Order.builder()
                .user(cart.getUser())
                .shippingAddress(clonedAddress)
                .items(orderItems)
                .subtotal(cart.getSubtotal())
                .shippingCost(cart.getShippingCost() != null ? cart.getShippingCost() : DELIVERY_FEE)
                .discount(cart.getDiscount() != null ? cart.getDiscount(): BigDecimal.valueOf(0))
                .tax(cart.getTax() != null ? cart.getTax() : BigDecimal.valueOf(0))
                .totalAmount(cart.getTotalAmount())
                .paymentMethod(paymentMethod)
                .paymentStatus(paymentMethod.equalsIgnoreCase("COD") ? "Pending" : "Paid")
                .orderStatus("Confirmed")
                .createdAt(LocalDateTime.now())
                .build();

        orderItems.forEach(i -> i.setOrder(order));

        // Step 6️⃣: Clone applied offer if any
        if (cart.getAppliedOffer() != null) {
            order.setAppliedOffer(OfferCloneUtil.cloneFromOffer(cart.getAppliedOffer()));
        }

        // Step 7️⃣: Generate unique order code + persist
        Order savedOrder = generateAndSaveOrder(order, cart.getTotalAmount().doubleValue());

        // Step 8️⃣: Clear the cart (cascade handles items)
        cartRepository.delete(cart);

        return OrderMapper.toOrderDTO(savedOrder);
    }

    /**
     * ✅ Return all orders for logged-in user (sorted by newest first)
     */
    public List<OrderDTO> getOrdersByUser(User user) {
        return orderRepository.findByUserOrderByCreatedAtDesc(user)
                .stream()
                .map(OrderMapper::toOrderDTO)
                .toList();
    }

    /**
     * ✅ Generate daily sequence-based order code (thread-safe using DB)
     */
    @Transactional
    public Order generateAndSaveOrder(Order order, Double totalAmount) {
        LocalDate today = LocalDate.now();

        // Atomic counter increment
        int updated = sequenceRepository.incrementCounter(today);
        int counterValue;

        if (updated == 0) {
            OrderSequence seq = new OrderSequence();
            seq.setSeqDate(today);
            seq.setCurrentValue(1);
            sequenceRepository.save(seq);
            counterValue = 1;
        } else {
            counterValue = sequenceRepository.findById(today)
                    .map(OrderSequence::getCurrentValue)
                    .orElseThrow(() -> new IllegalStateException("Order sequence not found"));
        }

        String orderCode = String.format("%s-%s-%04d", PREFIX, today.format(DATE_FORMATTER), counterValue);
        order.setCode(orderCode);
        order.setTotalAmount(BigDecimal.valueOf(totalAmount));

        return orderRepository.save(order);
    }

    /**
     * ✅ Validate cart before placing order.
     */
    private void validateCartBeforeOrder(Cart cart) {
        if (cart == null) {
            throw new IllegalStateException("Cart not found");
        }
        if (cart.getUser() == null) {
            throw new IllegalStateException("User not found");
        }
        if (cart.getShippingAddress() == null) {
            throw new IllegalStateException("Shipping address is required");
        }
        if (cart.getItems() == null || cart.getItems().isEmpty()) {
            throw new IllegalStateException("Cart has no items");
        }
    }
}
