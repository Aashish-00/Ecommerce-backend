package com.EcommerceBackend.service;

import com.EcommerceBackend.dto.OrderDto;
import com.EcommerceBackend.entity.Order;
import com.EcommerceBackend.entity.Product;
import com.EcommerceBackend.entity.User;
import com.EcommerceBackend.repository.OrderRepository;
import com.EcommerceBackend.repository.ProductRepository;
import com.EcommerceBackend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepo;
    private final UserRepository userRepo;
    private final ProductRepository productRepo;

    public OrderService(OrderRepository orderRepo, UserRepository userRepo, ProductRepository productRepo) {
        this.orderRepo = orderRepo;
        this.userRepo = userRepo;
        this.productRepo = productRepo;
    }

    public Order createOrder(OrderDto dto) {

        User user = userRepo.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Product product = productRepo.findById(dto.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        Order order = Order.builder()
                .user(user)
                .product(product)
                .quantity(dto.getQuantity())
                .totalPrice(product.getPrice() * dto.getQuantity())
                .build();

        return orderRepo.save(order);
    }

    public List<Order> getAll() {
        return orderRepo.findAll();
    }

    public Order getById(Long id) {
        return orderRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    public Order updateOrder(Long id, OrderDto dto) {

        Order o = getById(id);

        User user = userRepo.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Product product = productRepo.findById(dto.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        o.setUser(user);
        o.setProduct(product);
        o.setQuantity(dto.getQuantity());
        o.setTotalPrice(product.getPrice() * dto.getQuantity());

        return orderRepo.save(o);
    }

    public void delete(Long id) {
        orderRepo.deleteById(id);
    }
}
