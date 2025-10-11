package com.miostore.product.service;



import com.miostore.product.dto.ProductDescriptionDTO;
import com.miostore.product.entity.Product;
import com.miostore.product.entity.ProductDescription;
import com.miostore.product.repository.ProductDescriptionRepository;
import com.miostore.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class ProductDescriptionService {

    private final ProductDescriptionRepository repository;
    private final ProductRepository productRepository;

    public ProductDescriptionDTO getByProductId(Long productId) {
        ProductDescription desc = repository.findByProductId(productId)
                .orElseThrow(() -> new NoSuchElementException("No description found for Product ID: " + productId));

        return mapToDto(desc);
    }

    public ProductDescriptionDTO save(Long productId, ProductDescriptionDTO dto) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new NoSuchElementException("Product not found with ID: " + productId));

        ProductDescription entity = ProductDescription.builder()
                .product(product)
                .headline(dto.getHeadline())
                .overview(dto.getOverview())
                .nutritionalHighlights(dto.getNutritionalHighlights())
                .culinaryVersatility(dto.getCulinaryVersatility())
                .healthBenefits(dto.getHealthBenefits())
                .sustainability(dto.getSustainability())
                .callToAction(dto.getCallToAction())
                .seoTitle(dto.getSeoTitle())
                .seoDescription(dto.getSeoDescription())
                .seoKeywords(dto.getSeoKeywords())
                .build();

        repository.save(entity);
        return dto;
    }

    private ProductDescriptionDTO mapToDto(ProductDescription desc) {
        return ProductDescriptionDTO.builder()
                .headline(desc.getHeadline())
                .overview(desc.getOverview())
                .nutritionalHighlights(desc.getNutritionalHighlights())
                .culinaryVersatility(desc.getCulinaryVersatility())
                .healthBenefits(desc.getHealthBenefits())
                .sustainability(desc.getSustainability())
                .callToAction(desc.getCallToAction())
                .seoTitle(desc.getSeoTitle())
                .seoDescription(desc.getSeoDescription())
                .seoKeywords(desc.getSeoKeywords())
                .build();
    }
}
