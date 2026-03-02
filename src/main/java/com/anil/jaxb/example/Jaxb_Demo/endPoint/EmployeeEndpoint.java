package com.anil.jaxb.example.Jaxb_Demo.endPoint;

import com.anil.jaxb.example.Jaxb_Demo.model.EmployeeData;
import com.anil.jaxb.example.Jaxb_Demo.service.EmployeeService;
import com.example.employee.generated.GetEmployeeRequest;
import com.example.employee.generated.GetEmployeeResponse;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
public class EmployeeEndpoint {

    private static final String NAMESPACE = "http://example.com/employee";
    private final EmployeeService service;

    public EmployeeEndpoint(EmployeeService service) {
        this.service = service;
    }

    @PayloadRoot(namespace = NAMESPACE, localPart = "getEmployeeRequest")
    @ResponsePayload
    public GetEmployeeResponse getEmployee(@RequestPayload GetEmployeeRequest request) {

        EmployeeData data = service.getEmployee(request.getId());

        GetEmployeeResponse response = new GetEmployeeResponse();
        response.setId(data.getId());
        response.setName(data.getName());
        response.setDepartment(data.getDepartment());
        response.setSalary(data.getSalary());

        return response;
    }
}