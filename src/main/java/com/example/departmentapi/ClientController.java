package com.example.departmentapi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/clients")
@CrossOrigin(origins = "http://localhost:5173") // Match your React app's port
public class ClientController {

    @Autowired
    private ClientRepository clientRepository;

    @PostMapping
    public ResponseEntity<String> createClient(@RequestBody Client client) {
        clientRepository.save(client);
        return ResponseEntity.ok("Client inserted");
    }
}