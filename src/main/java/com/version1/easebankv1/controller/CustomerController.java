// src/main/java/com/version1/easebankv1/controller/CustomerController.java
package com.version1.easebankv1.controller;

import com.version1.easebankv1.dto.CustomerDTO;
import com.version1.easebankv1.model.Customer;
import com.version1.easebankv1.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
public class Customer { // Renamed

    @Autowired
    private CustomerService customerService;

    @GetMapping
    public String getCustomer(){
        return "Hello Customer";
    }

    @GetMapping("/{customerId}")
    public CustomerDTO getCustomerById(@PathVariable String customerId) {
        return customerService.getCustomerById(customerId);
    }

    @PostMapping
    public CustomerDTO saveCustomer(@RequestBody CustomerDTO customerDTO) {
        return customerService.saveCustomer(customerDTO);
    }

    @PostMapping("/customer/saveOrUpdate")
    public ResponseEntity<Customer> saveOrUpdate(@RequestBody Customer customer, @RequestParam String password) {
        Customer saved = customerService.saveOrUpdateCustomer(customer, password);
        return ResponseEntity.ok(saved);
    }
}