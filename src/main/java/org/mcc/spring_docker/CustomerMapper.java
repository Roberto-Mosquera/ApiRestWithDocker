package org.mcc.spring_docker;

public class CustomerMapper {
    public static CustomerEntity CustomerDTOToCustomerEntity(CustomerDTO customerDTO) {
        return new CustomerEntity(
                null,
                customerDTO.name(),
                customerDTO.email()
        );
    }

    public static CustomerDTO CustomerEntityToCustomerDTO(CustomerEntity customerEntity) {
        return new CustomerDTO(
                customerEntity.getName(),
                customerEntity.getEmail()
        );
    }
}
