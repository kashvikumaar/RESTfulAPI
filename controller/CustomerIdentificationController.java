package com.example.first.controller;

import com.example.first.entity.CustomerIdentification;
import com.example.first.service.CustomerIdentificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customer-identifications")
public class CustomerIdentificationController {
    
    @Autowired
    private CustomerIdentificationService service;
    
    @GetMapping
    public List<CustomerIdentification> getAll() {
        return service.getAll();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<CustomerIdentification> getById(@PathVariable Long id) {
        return service.getById(id)
            .map(identification -> new ResponseEntity<>(identification, HttpStatus.OK))
            .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    @PostMapping
    public ResponseEntity<CustomerIdentification> create(@RequestBody CustomerIdentification identification) {
        CustomerIdentification saved = service.create(identification);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<CustomerIdentification> update(@PathVariable Long id, @RequestBody CustomerIdentification identificationDetails) {
        try {
            CustomerIdentification updated = service.update(id, identificationDetails);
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