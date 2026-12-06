package com.example.demo.Controller;

import com.example.demo.Entity.Order;
import com.example.demo.Services.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/orders") @RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @GetMapping public List<Order> getAll() { return orderService.getAll(); }
    @GetMapping("/{id}") public Order getById(@PathVariable Long id) { return orderService.getById(id); }
    @PostMapping public Order create(@RequestBody Order order) { return orderService.create(order); }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { orderService.delete(id); }
}