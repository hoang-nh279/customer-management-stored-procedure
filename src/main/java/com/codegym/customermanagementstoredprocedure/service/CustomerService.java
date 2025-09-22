package com.codegym.customermanagementstoredprocedure.service;

import com.codegym.customermanagementstoredprocedure.repository.ICustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerService implements ICustomerService {
    @Autowired
    private ICustomerRepository iCustomerRepository;

    @Override
    public boolean saveWithStoredProcedure(com.codegym.customermanagementstoredprocedure.model.Customer customer) {
        return iCustomerRepository.saveWithStoredProcedure(customer);
    }
}
