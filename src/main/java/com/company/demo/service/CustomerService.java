package com.company.demo.service;

import com.company.demo.endpoint.event.EventProducer;
import com.company.demo.endpoint.event.model.CustomerImageUploadRequested;
import com.company.demo.entity.Customer;
import com.company.demo.file.bucket.BucketComponent;
import com.company.demo.repository.CustomerRepository;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

    @Service
    @AllArgsConstructor
    public class CustomerService {

        private final CustomerRepository customerRepository;
        private final BucketComponent bucketComponent;
        private final EventProducer<CustomerImageUploadRequested> eventProducer;

        public Customer create(String id, String fileName, String email, LocalDateTime createdAt) {
            Customer customer = new Customer(id, fileName, email, createdAt);
            customerRepository.save(customer);

            String uploadUrl = bucketComponent.presign(fileName, Duration.ofMinutes(15)).toString();

            var event = CustomerImageUploadRequested.builder()
                    .email(email)
                    .fileName(fileName)
                    .uploadUrl(uploadUrl)
                    .build();
            eventProducer.accept(List.of(event));

            return customer;
        }

        public List<Customer> findAll() {
            return customerRepository.findAll();
        }
    }
}
