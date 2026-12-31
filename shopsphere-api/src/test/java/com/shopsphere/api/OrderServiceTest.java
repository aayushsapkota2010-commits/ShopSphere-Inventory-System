
package com.shopsphere.api.service;

import com.shopsphere.api.dto.OrderItemRequest;
import com.shopsphere.api.dto.OrderRequest;
import com.shopsphere.api.entity.Order;
import com.shopsphere.api.entity.Product;
import com.shopsphere.api.exception.InsufficientStockException;
import com.shopsphere.api.exception.ResourceNotFoundException;
import com.shopsphere.api.repository.OrderRepository;
import com.shopsphere.api.repository.ProductRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private OrderService orderService;

    private Product product;

    @BeforeEach
    void setUp() {
        product = new Product();
        product.setId(1L);
        product.setName("Laptop");
        product.setPrice(50000);
        product.setStockQuantity(10);
    }

    private OrderRequest createOrderRequest(Long productId, int quantity) {

        OrderItemRequest item = new OrderItemRequest();
        item.setProductId(productId);
        item.setQuantity(quantity);

        OrderRequest request = new OrderRequest();
        request.setItems(List.of(item));

        return request;
    }

    // Test 1: Successful order placement
    @Test
    void testPlaceOrderSuccessfully() {

        OrderRequest request = createOrderRequest(1L, 2);

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        when(orderRepository.save(any(Order.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Order savedOrder = orderService.placeOrder(request);

        assertNotNull(savedOrder);
        assertEquals(Order.Status.PENDING, savedOrder.getStatus());

        verify(orderRepository, times(1)).save(any(Order.class));
    }

    // Test 2: Order rejected due to insufficient stock
    @Test
    void testPlaceOrderWithInsufficientStock() {

        product.setStockQuantity(1);

        OrderRequest request = createOrderRequest(1L, 5);

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        assertThrows(
                InsufficientStockException.class,
                () -> orderService.placeOrder(request)
        );

        verify(orderRepository, never()).save(any(Order.class));
        assertEquals(1, product.getStockQuantity());
    }

    // Test 3: Order rejected when product does not exist
    @Test
    void testPlaceOrderWithMissingProduct() {

        OrderRequest request = createOrderRequest(99L, 2);

        when(productRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> orderService.placeOrder(request)
        );

        verify(orderRepository, never()).save(any(Order.class));
    }

    // Test 4: Stock correctly reduced after successful order
    @Test
    void testStockReducedAfterSuccessfulOrder() {

        OrderRequest request = createOrderRequest(1L, 3);

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        when(orderRepository.save(any(Order.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        orderService.placeOrder(request);

        assertEquals(7, product.getStockQuantity());
    }
}
