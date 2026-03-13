package com.example.first.controller;

import com.example.first.entity.CustomerDetail;
import com.example.first.service.CustomerDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customer-details")
public class CustomerDetailController {
    
    @Autowired
    private CustomerDetailService service;
    
    @GetMapping
    public List<CustomerDetail> getAll() {
        return service.getAllCustomers();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<CustomerDetail> getById(@PathVariable Long id) {
        return service.getCustomerById(id)
            .map(customer -> new ResponseEntity<>(customer, HttpStatus.OK))
            .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    @PostMapping
    public ResponseEntity<CustomerDetail> create(@RequestBody CustomerDetail customer) {
        CustomerDetail saved = service.createCustomer(customer);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<CustomerDetail> update(@PathVariable Long id, @RequestBody CustomerDetail customerDetails) {
        try {
            CustomerDetail updated = service.updateCustomer(id, customerDetails);
            return new ResponseEntity<>(updated, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteCustomer(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}