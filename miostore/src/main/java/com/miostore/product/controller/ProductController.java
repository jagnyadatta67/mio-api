package com.miostore.product.controller;




import com.miostore.product.ProductFacade;
import com.miostore.product.dto.ProductDTO;
import com.miostore.product.entity.Product;
import com.miostore.product.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.CacheControl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;
import java.util.List;

@RestController
@RequestMapping("/api/products")

@Tag(name = "Products", description = "Product management APIs")
public class ProductController {

    private final ProductService productService;
    private final ProductFacade productFacade;

    public ProductController(ProductService productService, ProductFacade productFacade) {
        this.productService = productService;
        this.productFacade = productFacade;
    }

    @GetMapping
    @Operation(summary = "List all products")
    public ResponseEntity<List<ProductDTO>> getAll() {

        List<ProductDTO> products = productService.getAllProducts();

        CacheControl cacheControl = CacheControl
                .maxAge(Duration.ofMinutes(30)) // Cache for 30 minutes
                .cachePublic()
                .mustRevalidate();

        return ResponseEntity
                .ok()
                .body(products);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a product by ID")
    public ResponseEntity<ProductDTO> getById(@PathVariable Long id) {
        ProductDTO product= productFacade.getProduct(id);

        return ResponseEntity
                .ok()

                .body(product);
    }

    @PostMapping
    @Operation(summary = "Create a new product")
    public Product create(@RequestBody Product product) {
        return productService.createProduct(product);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a product")
    public Product update(@PathVariable Long id, @RequestBody Product product) {
        return productService.updateProduct(id, product);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a product")
    public void delete(@PathVariable Long id) {
        productService.deleteProduct(id);
    }


    @GetMapping("/category/{categoryId}")
    @Operation(summary = "Get products by category")
    public List<Product> getByCategory(@PathVariable Long categoryId) {
        return productService.getByCategory(categoryId);
    }
}
