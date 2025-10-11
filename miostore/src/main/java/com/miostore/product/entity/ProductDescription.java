package com.miostore.product.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "product_descriptions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductDescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 🔗 Link to Product
    @OneToOne
    @JoinColumn(name = "product_id", nullable = false, unique = true)
    private Product product;

    private String headline;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String overview;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String nutritionalHighlights;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String culinaryVersatility;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String healthBenefits;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String sustainability;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String callToAction;

    private String seoTitle;
    private String seoDescription;
    private String seoKeywords;
}

