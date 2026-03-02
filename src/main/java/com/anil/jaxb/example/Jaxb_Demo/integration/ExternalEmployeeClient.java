package com.anil.jaxb.example.Jaxb_Demo.integration;

import com.anil.jaxb.example.Jaxb_Demo.model.EmployeeData;
import org.springframework.stereotype.Component;

@Component
public class ExternalEmployeeClient {

    public EmployeeData fetchEmployee(Long id) {

        // Simulating external system call

        if (id == 0) {
            throw new RuntimeException("Invalid employee id");
        }

        EmployeeData data = new EmployeeData();
        data.setId(id);
        data.setName("Anil Reddy");
        data.setDepartment("IT");
        data.setSalary(95000);

        return data;
    }
}