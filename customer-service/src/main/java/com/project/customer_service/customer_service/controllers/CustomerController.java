package com.project.customer_service.customer_service.controllers;

import com.project.customer_service.customer_service.dto.CustomerDto;
import com.project.customer_service.customer_service.services.CustomerService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/customers")
public class CustomerController {
    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    // ---------------- Create Customer ----------------
    @PostMapping
    public ResponseEntity<CustomerDto> createCustomer(
            @Valid @RequestBody CustomerDto customerDto) {
        CustomerDto response = customerService.createCustomer(customerDto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // ---------------- Get Customer by ID ----------------
    @GetMapping("/id")
    public ResponseEntity<CustomerDto> getCustomerId(@PathVariable Long id) {
        CustomerDto response = customerService.getCustomerById(id);
        return ResponseEntity.ok(response);
    }

    // ---------------- Get All Customers (with Pagination + Sorting) ----------------
    @GetMapping
    public ResponseEntity<Page<CustomerDto>> getAllCustomers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir
    ) {
        return ResponseEntity.ok(customerService.getAllCustomers(page, size, sortBy, sortDir));
    }

    // ---------------- Update Customer ----------------
    @PutMapping("/{customerId}")
    public ResponseEntity<CustomerDto> updateCustomer(@PathVariable Long customerId, @Valid @RequestBody CustomerDto customerDto) {
        CustomerDto updated = customerService.updateCustomer(customerId, customerDto);
        return ResponseEntity.ok(updated);
    }

    // ---------------- Delete Customer ----------------
    @DeleteMapping
    public ResponseEntity<CustomerDto> deleteCustomer(
            @PathVariable Long customerId
    ) {
        customerService.deleteCustomer(customerId);
        return ResponseEntity.noContent().build();
    }
}
