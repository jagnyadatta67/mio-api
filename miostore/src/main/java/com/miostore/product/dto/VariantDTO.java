package com.miostore.product.dto;

import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VariantDTO {
    private String sku;
    private String unitLabel;
    private BigDecimal price;
    private BigDecimal salePrice;
    private Integer quantity;
    private String color;
    private String colorHex;
    private List<String> variantImageUrl;
    private String variantThumbImageUrl;

}
