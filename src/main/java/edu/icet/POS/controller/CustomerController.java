package edu.icet.POS.controller;

import edu.icet.POS.model.Customer;
import edu.icet.POS.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
/*
    @RestController annotation consists with two major annotations.
    @Controller → tells Spring this class handles web requests
    @ResponseBody → tells Spring to return data directly as JSON, not a web page

    Therefor for Simply this annotation tells Spring that this class will handle REST API requests
    and return responses as JSON
*/
public class CustomerController {
/*
   CustomerService customerService = new CustomerService();
   In the above line, I am creating the object manually. If I remove
   'new CustomerService();', the variable will remain null and the code
   will throw a NullPointerException. This means I am manually
   injecting the dependency (creating the object myself).
*/
    @Autowired
    CustomerService customerService;
/*
   But in Spring Boot, we do NOT create the object manually.
   Spring will handle that job.

   When we use @Autowired, we are telling Spring to handle dependency injection.
   Spring looks for a CustomerService bean inside the IoC (Inversion of Control)
   container, creates the object automatically, and injects it into this variable.
*/

    @GetMapping("/products/v1")
/*
*   what @GetMapping dies is when a GET request comes to this URL, run this method.
* */
    List<Customer> getCustomerListParents(){
        return customerService.getCustomerListParents();
    }

    @GetMapping("/products/v2")
    List<Customer> getCustomerListChild(){
        return customerService.getCustomerListChild();
    }
}
