package com.example.first.controller;

import com.example.first.entity.CustomerAddress;
import com.example.first.service.CustomerAddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customer-addresses")
public class CustomerAddressController {
    
    @Autowired
    private CustomerAddressService service;
    
    @GetMapping
    public List<CustomerAddress> getAll() {
        return service.getAll();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<CustomerAddress> getById(@PathVariable Long id) {
        return service.getById(id)
            .map(address -> new ResponseEntity<>(address, HttpStatus.OK))
            .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    @PostMapping
    public ResponseEntity<CustomerAddress> create(@RequestBody CustomerAddress address) {
        CustomerAddress saved = service.create(address);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<CustomerAddress> update(@PathVariable Long id, @RequestBody CustomerAddress addressDetails) {
        try {
            CustomerAddress updated = service.update(id, addressDetails);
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