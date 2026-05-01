package com.example.department_service.client;

import java.util.List;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

import com.example.department_service.model.Employee;

@HttpExchange
public interface EmployeeClient {

    @GetExchange("employee/department/{departmentId}")
    public List<Employee> findByDepartmentId(@PathVariable Long departmentId) ;
}
