package com.miostore.calculation.service;

import com.miostore.cart.repository.CartRepository;
import com.miostore.order.entity.Cart;
import com.miostore.order.entity.CartItem;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class DefaultPriceCalculationService {

    private final TaxService taxService;
    private final DiscountService discountService;
    private final DeliveryFeeService deliveryFeeService;
    private final CartRepository cartRepository;

    /**
     * ✅ Core recalculation logic, used after any cart modification.
     */
    @Transactional
    public Cart calculatePrices(Cart cart) {
        BigDecimal subtotal = BigDecimal.ZERO;

        // 🧾 Item-level totals
        for (CartItem item : cart.getItems()) {
            BigDecimal itemTotal = item.getPrice()
                    .multiply(BigDecimal.valueOf(item.getQuantity()));
            item.setTotalPrice(itemTotal);
            subtotal = subtotal.add(itemTotal);
        }

        // 💸 Discounts / coupons
        BigDecimal discount = discountService.calculateDiscount(cart);
        cart.setDiscount(discount);

        // 🚚 Delivery
        BigDecimal deliveryFee = deliveryFeeService.calculateDeliveryFee(cart);
        cart.setShippingCost(deliveryFee);

        // 🧮 Tax
        BigDecimal tax = taxService.calculateTax(cart);
        cart.setTax(tax);

        // ✅ Final amount
        BigDecimal total = subtotal.subtract(discount).add(deliveryFee).add(tax);
        cart.setTotalAmount(total);

        // Single DB write for entire cart (cascade saves items)
        return cartRepository.save(cart);
    }
}
