package com.miostore.calculation.service;

import com.miostore.order.entity.Cart;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
@Service
public class DiscountService {
    public BigDecimal calculateDiscount(Cart cart) {

        return BigDecimal.ONE;
    }
}
