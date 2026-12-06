package com.example.demo.Services;

import com.example.demo.Entity.Client;
import com.example.demo.Repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service @RequiredArgsConstructor
public class ClientService {
    private final ClientRepository clientRepository;

    public List<Client> getAll() { return clientRepository.findAll(); }
    public Client getById(Long id) { return clientRepository.findById(id).orElseThrow(() -> new RuntimeException("Client non trouvé")); }
    public Client create(Client client) { return clientRepository.save(client); }
    public void delete(Long id) { clientRepository.deleteById(id); }
}