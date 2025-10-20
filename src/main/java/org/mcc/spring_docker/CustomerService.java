package org.mcc.spring_docker;

import java.util.List;
import java.util.UUID;

public interface CustomerService {
    CustomerDTO save(CustomerDTO customerDTO);
    CustomerDTO findById(UUID id);
    List<CustomerEntity> findAll();
}
