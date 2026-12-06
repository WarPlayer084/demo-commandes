package com.example.demo.Services;

import com.example.demo.Entity.Order;
import com.example.demo.Repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service @RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;

    public List<Order> getAll() { return orderRepository.findAll(); }
    public Order getById(Long id) { return orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Commande non trouvée")); }
    public Order create(Order order) { return orderRepository.save(order); }
    public void delete(Long id) { orderRepository.deleteById(id); }
}