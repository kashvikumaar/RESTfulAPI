package com.example.first.controller;

import com.example.first.entity.CustomerProofOfId;
import com.example.first.service.CustomerProofOfIdService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customer-proofs")
public class CustomerProofOfIdController {
    
    @Autowired
    private CustomerProofOfIdService service;
    
    @GetMapping
    public List<CustomerProofOfId> getAll() {
        return service.getAll();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<CustomerProofOfId> getById(@PathVariable Long id) {
        return service.getById(id)
            .map(proof -> new ResponseEntity<>(proof, HttpStatus.OK))
            .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    @PostMapping
    public ResponseEntity<CustomerProofOfId> create(@RequestBody CustomerProofOfId proof) {
        CustomerProofOfId saved = service.create(proof);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<CustomerProofOfId> update(@PathVariable Long id, @RequestBody CustomerProofOfId proofDetails) {
        try {
            CustomerProofOfId updated = service.update(id, proofDetails);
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