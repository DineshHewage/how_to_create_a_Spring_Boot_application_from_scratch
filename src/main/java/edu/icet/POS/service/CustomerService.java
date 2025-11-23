package edu.icet.POS.service;

import edu.icet.POS.model.Customer;
import org.springframework.stereotype.Service;
import java.util.Arrays;
import java.util.List;

@Service
/*
*   This class is a business logic component.
*   Spring should create and manage its object automatically in the IOC container.
* */

public class CustomerService {
    public List<Customer> getCustomerListParents(){
        return Arrays.asList(
                new Customer("Dinesh",35),
                new Customer("Nirosha",34)
        );
    }

    public List<Customer> getCustomerListChild(){
        return Arrays.asList(
                new Customer("Liyana",1),
                new Customer("Hiruja",23)
        );
    }
}
