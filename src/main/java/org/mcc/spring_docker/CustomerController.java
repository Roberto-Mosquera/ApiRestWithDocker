package org.mcc.spring_docker;


import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    private final CustomerService customerService;
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping()
    public CustomerDTO save(@RequestBody  CustomerDTO customerDTO) {
        CustomerDTO customerDTO1 = customerService.save(customerDTO);
        return customerDTO1;
    }

    @GetMapping("/{id}")
    public CustomerDTO getCustomer(UUID id) {
        return customerService.findById(id);
    }

    @GetMapping("/list")
    public List<CustomerEntity> getCustomers() {
        return customerService.findAll();
    }
}
