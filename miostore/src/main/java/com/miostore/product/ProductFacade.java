package com.miostore.product;

import com.miostore.product.dto.ProductDTO;
import com.miostore.product.entity.Product;
import com.miostore.product.mapper.ProductMapper;
import com.miostore.product.repository.ProductRepository;
import com.miostore.product.service.ProductService;
import org.springframework.stereotype.Component;

@Component
public class ProductFacade {

    private final ProductService productService;

    public ProductFacade(ProductService productService) {
        this.productService = productService;
    }

    public ProductDTO getProduct(Long id) {
        return ProductMapper.toDTO( productService.getProduct(id));
    }
}
