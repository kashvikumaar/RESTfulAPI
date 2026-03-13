package com.example.first.controller;

import com.example.first.entity.CustomerContactInformation;
import com.example.first.service.CustomerContactInformationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customer-contacts")
public class CustomerContactInformationController {
    
    @Autowired
    private CustomerContactInformationService service;
    
    @GetMapping
    public List<CustomerContactInformation> getAll() {
        return service.getAll();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<CustomerContactInformation> getById(@PathVariable Long id) {
        return service.getById(id)
            .map(contact -> new ResponseEntity<>(contact, HttpStatus.OK))
            .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    @PostMapping
    public ResponseEntity<CustomerContactInformation> create(@RequestBody CustomerContactInformation contact) {
        CustomerContactInformation saved = service.create(contact);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<CustomerContactInformation> update(@PathVariable Long id, @RequestBody CustomerContactInformation contactDetails) {
        try {
            CustomerContactInformation updated = service.update(id, contactDetails);
            return new ResponseEntity<>(updated, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}