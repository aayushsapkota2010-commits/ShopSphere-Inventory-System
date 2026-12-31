
package com.shopsphere.api.controller;

import com.shopsphere.api.dto.CreateProductRequest;
import com.shopsphere.api.entity.Product;
import com.shopsphere.api.service.ProductService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<Product> addProduct(
            @Valid @RequestBody CreateProductRequest request) {

        Product product = new Product();
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setStockQuantity(request.getStockQuantity());

        Product savedProduct = productService.addProduct(product);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedProduct);
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    @GetMapping("/{id}")
public ResponseEntity<Product> getProductById(@PathVariable Long id) {

    return productService.getProductById(id)
            .map(ResponseEntity::ok)
            .orElseGet(() -> ResponseEntity.notFound().build());
}

    @GetMapping("/low-stock")
    public ResponseEntity<List<Product>> getLowStockProducts(
            @RequestParam(defaultValue = "5") int threshold) {

        if (threshold < 0) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(productService.getLowStockProducts(threshold));
    }

    @GetMapping("/{id}/stock")
public ResponseEntity<Integer> getProductStock(@PathVariable Long id) {
    return ResponseEntity.ok(productService.getProductStock(id));
}
}
