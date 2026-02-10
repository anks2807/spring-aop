package com.tothenew.spring_aop.controller;

import com.tothenew.spring_aop.model.Employee;
import com.tothenew.spring_aop.service.EmployeeService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/employee")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping(value = "/add")
    public String addEmployee(@RequestBody Employee employee, @RequestParam String role){
        employeeService.createEmployee(employee, role);
        return "Employee added successfully";
    }

    @GetMapping(value = "/all")
    public List<Employee> getAllEmployees(@RequestParam String role){
        return employeeService.getAllEmployees(role);
    }

}
