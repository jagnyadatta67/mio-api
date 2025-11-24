package com.miostore.order.dto;


import com.miostore.address.dto.AddressRequest;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderDTO {
    private String orderNumber;
    private String createdDate;
    private BigDecimal subtotal;
    private BigDecimal totalAmount;
    private BigDecimal deliveryFee;
    private String paymentMethod;
    private String paymentStatus;
    private AddressRequest shippingAddress;
    private List<OrderItemDTO> items;
    private String orderStatus;
}
