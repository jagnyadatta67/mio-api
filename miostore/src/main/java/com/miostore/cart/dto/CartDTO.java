package com.miostore.cart.dto;

import com.miostore.address.dto.AddressRequest;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Cart response object")
public class CartDTO {

    @Schema(description = "Cart ID", example = "10")
    private Long id;

    @Schema(description = "User identifier (email or phone)", example = "9876543210")
    private String userIdentifier;

    @Schema(description = "List of items in the cart")
    private List<CartItemDTO> items;

    @Schema(description = "Total amount of all cart items", example = "450.00")
    private BigDecimal totalAmount;
    @Schema(description = "Cart Shipping Address", example = "KS-BLR")
    private AddressRequest address;
}
