package com.example.demo.Controller;

import com.example.demo.Entity.Client;
import com.example.demo.Services.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/clients") @RequiredArgsConstructor
public class ClientController {
    private final ClientService clientService;

    @GetMapping public List<Client> getAll() { return clientService.getAll(); }
    @GetMapping("/{id}") public Client getById(@PathVariable Long id) { return clientService.getById(id); }
    @PostMapping public Client create(@RequestBody Client client) { return clientService.create(client); }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { clientService.delete(id); }
}