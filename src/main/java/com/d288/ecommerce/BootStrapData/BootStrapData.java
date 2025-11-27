package com.d288.ecommerce.BootStrapData;

import com.d288.ecommerce.entities.Customer;
import com.d288.ecommerce.dao.CustomerRepository;
import com.d288.ecommerce.dao.DivisionRepository;

import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;

import jakarta.annotation.PostConstruct;

import java.util.Date;

@Component
public class BootStrapData {
    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private DivisionRepository divisionRepository;

    @PostConstruct
    public void loadStartingData() {
        if(customerRepository.count() > 1) {
            System.out.println("Sample Customers already exist or are unnecessary");
        } else {
            Customer customer_1 = new Customer();
            customer_1.setFirstName("Jim");
            customer_1.setLastName("Bob");
            customer_1.setPostal_code("00001");
            customer_1.setAddress("001 Main St.");
            customer_1.setPhone("1111111111");
            customer_1.setDivision(divisionRepository.findAll().get(1));
            customer_1.setCreate_date(new Date());
            customer_1.setLast_update(new Date());

            Customer customer_2 = new Customer();
            customer_2.setFirstName("Tim");
            customer_2.setLastName("Bob");
            customer_2.setPostal_code("00002");
            customer_2.setAddress("002 Main St.");
            customer_2.setPhone("2222222222");
            customer_2.setDivision(divisionRepository.findAll().get(2));
            customer_2.setCreate_date(new Date());
            customer_2.setLast_update(new Date());

            Customer customer_3 = new Customer();
            customer_3.setFirstName("Bim");
            customer_3.setLastName("Job");
            customer_3.setPostal_code("00003");
            customer_3.setAddress("003 Main St.");
            customer_3.setPhone("33333333333");
            customer_3.setDivision(divisionRepository.findAll().get(3));
            customer_3.setCreate_date(new Date());
            customer_3.setLast_update(new Date());

            Customer customer_4 = new Customer();
            customer_4.setFirstName("King");
            customer_4.setLastName("Kon");
            customer_4.setPostal_code("00004");
            customer_4.setAddress("004 Main St.");
            customer_4.setPhone("4444444444");
            customer_4.setDivision(divisionRepository.findAll().get(4));
            customer_4.setCreate_date(new Date());
            customer_4.setLast_update(new Date());

            Customer customer_5 = new Customer();
            customer_5.setFirstName("Sim");
            customer_5.setLastName("Tom");
            customer_5.setPostal_code("00005");
            customer_5.setAddress("005 Main St.");
            customer_5.setPhone("5555555555");
            customer_5.setDivision(divisionRepository.findAll().get(5));
            customer_5.setCreate_date(new Date());
            customer_5.setLast_update(new Date());

            customerRepository.save(customer_1);
            customerRepository.save(customer_2);
            customerRepository.save(customer_3);
            customerRepository.save(customer_4);
            customerRepository.save(customer_5);

            System.out.println("Created sample customers");
        }
    }
}
