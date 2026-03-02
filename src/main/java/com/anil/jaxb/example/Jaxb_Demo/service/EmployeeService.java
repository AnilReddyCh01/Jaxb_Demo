package com.anil.jaxb.example.Jaxb_Demo.service;

import com.anil.jaxb.example.Jaxb_Demo.integration.ExternalEmployeeClient;
import com.anil.jaxb.example.Jaxb_Demo.model.EmployeeData;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    private final ExternalEmployeeClient client;

    public EmployeeService(ExternalEmployeeClient client) {
        this.client = client;
    }

    public EmployeeData getEmployee(Long id) {
        return client.fetchEmployee(id);
    }
}
