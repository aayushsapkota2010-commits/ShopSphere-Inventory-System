package com.shopsphere.api.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.shopsphere.api.entity.Product;
import com.shopsphere.api.exception.ResourceNotFoundException;
import com.shopsphere.api.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository){
        this.productRepository=productRepository;
    }
    

    public Product addProduct(Product product){
        return productRepository.save(product);
    }

    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }

    public Optional<Product> getProductById(Long id){
        return  productRepository.findById(id);
    }

    public List<Product> getLowStockProducts(int threshold) {
    return productRepository.findByStockQuantityLessThanEqual(threshold);
}

public int getProductStock(Long id) {
    Product product = getProductById(id)
            .orElseThrow(() ->
                    new ResourceNotFoundException(
                            "Product not found with ID: " + id));

    return product.getStockQuantity();
}
}
