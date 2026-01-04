package com.project.customer_service.customer_service.services;
import org.springframework.data.domain.Page;


import com.project.customer_service.customer_service.dto.CustomerDto;

public interface CustomerService {

    CustomerDto createCustomer(CustomerDto dto);

    CustomerDto getCustomerById(Long id);

    Page<CustomerDto> getAllCustomers(int page, int size, String sortBy, String sortDir);

    CustomerDto updateCustomer(Long id, CustomerDto dto);

    void deleteCustomer(Long id);


}
