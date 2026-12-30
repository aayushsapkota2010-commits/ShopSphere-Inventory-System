
package com.shopsphere.api.service;

import com.shopsphere.api.dto.OrderItemRequest;
import com.shopsphere.api.dto.OrderRequest;
import com.shopsphere.api.entity.Order;
import com.shopsphere.api.entity.OrderItem;
import com.shopsphere.api.entity.Product;
import com.shopsphere.api.repository.OrderRepository;
import com.shopsphere.api.repository.ProductRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.shopsphere.api.exception.ResourceNotFoundException;
import com.shopsphere.api.exception.InsufficientStockException;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public OrderService(
            OrderRepository orderRepository,
            ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public Order placeOrder(OrderRequest request) {

        if (request.getItems() == null || request.getItems().isEmpty()) {
            throw new IllegalArgumentException("Order must contain at least one item");
        }

        Map<Long, Integer> requestedQuantities = new HashMap<>();

        // Step 1: Validate and combine duplicate product IDs
        for (OrderItemRequest item : request.getItems()) {

            if (item.getProductId() == null || item.getQuantity() <= 0) {
                throw new IllegalArgumentException(
                        "Product ID must be valid and quantity must be greater than zero");
            }

            requestedQuantities.merge(
                    item.getProductId(),
                    item.getQuantity(),
                    Integer::sum
            );
        }

        // Step 2: Check every product and its available stock
        List<Product> products = new ArrayList<>();

        for (Map.Entry<Long, Integer> entry : requestedQuantities.entrySet()) {

            Product product = productRepository.findById(entry.getKey())
                    .orElseThrow(() -> new ResourceNotFoundException(
        "Product not found: " + entry.getKey()));

            if (product.getStockQuantity() < entry.getValue()) {
               throw new InsufficientStockException(
        "Insufficient stock for product: " + product.getName());
            }

            products.add(product);
        }

        // Step 3: Create order and reduce stock only after all checks pass
        Order order = new Order(Order.Status.PENDING);

        for (Product product : products) {

            int quantity = requestedQuantities.get(product.getId());

            product.setStockQuantity(
                    product.getStockQuantity() - quantity
            );

            OrderItem orderItem = new OrderItem(
                    product.getId(),
                    quantity,
                    product.getPrice()
            );

            order.addItem(orderItem);
        }

        return orderRepository.save(order);
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
        "Order not found with ID: " + id));
    }
}
