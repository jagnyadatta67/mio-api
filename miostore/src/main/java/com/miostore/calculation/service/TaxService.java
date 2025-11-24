package com.miostore.calculation.service;

import com.miostore.order.entity.Cart;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
@Service
public class TaxService {
    public BigDecimal calculateTax(Cart cart) {

        return new BigDecimal(1);
    }
}
