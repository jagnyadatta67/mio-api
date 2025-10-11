package com.miostore.product.dto;

import com.miostore.product.entity.Product;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductDescriptionDTO {

    private Long id;
    private ProductDTO product;
    private String headline;
    private String overview;
    private String nutritionalHighlights;
    private String culinaryVersatility;
    private String healthBenefits;
    private String sustainability;
    private String callToAction;
    private String seoTitle;
    private String seoDescription;
    private String seoKeywords;
}
