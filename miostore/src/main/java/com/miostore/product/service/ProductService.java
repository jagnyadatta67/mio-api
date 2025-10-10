package com.miostore.product.service;


import com.miostore.product.dto.ProductDTO;
import com.miostore.product.entity.Product;
import com.miostore.product.mapper.ProductMapper;
import com.miostore.product.repository.ProductRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepo;

    public ProductService(ProductRepository productRepo) {
        this.productRepo = productRepo;
    }

    @Cacheable("products")
    @Transactional(readOnly = true)
    public List<ProductDTO> getAllProducts() {
        List<Product> products= productRepo.findAllWithGraph();

        return ProductMapper.toDTOList(products);
    }

    public Product getProduct(Long id) {
        return productRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found: " + id));
    }

    public Product createProduct(Product product) {
        return productRepo.save(product);
    }

    public Product updateProduct(Long id, Product updated) {
        Product existing = getProduct(id);

        return productRepo.save(existing);
    }

    public void deleteProduct(Long id) {
        productRepo.deleteById(id);
    }



    public List<Product> getByCategory(Long categoryId) {
        return productRepo.findByCategoriesId(categoryId);
    }

}
