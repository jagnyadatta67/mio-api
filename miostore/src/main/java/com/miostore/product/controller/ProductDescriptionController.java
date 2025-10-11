package com.miostore.product.controller;


import com.miostore.product.dto.ProductDescriptionDTO;
import com.miostore.product.service.ProductDescriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@CrossOrigin
public class ProductDescriptionController {

    private final ProductDescriptionService service;

    @GetMapping("/{productId}/description")
    public ResponseEntity<ProductDescriptionDTO> getDescription(@PathVariable Long productId) {
        return ResponseEntity.ok(service.getByProductId(productId));
    }

    @PostMapping("/{productId}/description")
    public ResponseEntity<ProductDescriptionDTO> saveDescription(
            @PathVariable Long productId,
            @RequestBody ProductDescriptionDTO dto) {
        return ResponseEntity.ok(service.save(productId, dto));
    }
}
