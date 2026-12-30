package com.shopsphere.api.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shopsphere.api.entity.Product;
import com.shopsphere.api.service.ProductService;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;


    public ProductController(ProductService productService){
        this.productService=productService;
    }
    

    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody Product product) {
       Product savedProduct=productService.addProduct(product);
        
        return new ResponseEntity<>(savedProduct,HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {

        List<Product> products=productService.getAllProducts();

        return ResponseEntity.ok(products);
    }


    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {

        Optional<Product> product=productService.getProductById(id);
        
        if(product.isPresent()){
            return ResponseEntity.ok(product.get());
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/low-stock")
public ResponseEntity<List<Product>> getLowStockProducts(
        @RequestParam(defaultValue = "5") int threshold) {

    if (threshold < 0) {
        return ResponseEntity.badRequest().build();
    }

    List<Product> products = productService.getLowStockProducts(threshold);

    return ResponseEntity.ok(products);
}
    
    
    
}
