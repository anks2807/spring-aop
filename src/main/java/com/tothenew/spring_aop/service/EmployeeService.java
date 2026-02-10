package com.tothenew.spring_aop.service;

import com.tothenew.spring_aop.annotations.PreAuthorization;
import com.tothenew.spring_aop.dao.EmployeeData;
import com.tothenew.spring_aop.model.Employee;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeData employeeData;

    public EmployeeService(EmployeeData employeeData) {
        this.employeeData = employeeData;
    }

    public Employee getEmployeeId(int id) {
        return employeeData.getEmployeeById(id);
    }

    @PreAuthorization(values = {"ADMIN", "USER", "MANAGER"})
    public List<Employee> getAllEmployees(String role) {
        try {
            Thread.sleep(20);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        throw new RuntimeException("Simulated exception for testing AOP exception handling.");
        //return employeeData.getAllEmployees();
    }

    @PreAuthorization(values = {"ADMIN"})
    public void createEmployee(Employee employee, String role) {
        employeeData.addEmployee(employee);
    }
}
