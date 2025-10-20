package org.mcc.spring_docker;


import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository repository;

    public CustomerServiceImpl(CustomerRepository repository) {
        this.repository = repository;
    }

    @Override
    public CustomerDTO save(CustomerDTO customerDTO) {
        CustomerEntity customerEntity = CustomerMapper.CustomerDTOToCustomerEntity(customerDTO);
        customerEntity = repository.save(customerEntity);
        return CustomerMapper.CustomerEntityToCustomerDTO(customerEntity);
    }

    public CustomerDTO findById(UUID id) {
        CustomerEntity customerEntity = repository.findById(id).orElseThrow(() -> new RuntimeException("Customer with id " + id + " not found!"));
        return CustomerMapper.CustomerEntityToCustomerDTO(customerEntity);
    }

    @Override
    public List<CustomerEntity> findAll() {
        return repository.findAll().stream().toList();
    }

}
