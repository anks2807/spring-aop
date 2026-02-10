package com.tothenew.spring_aop.dao;

import com.tothenew.spring_aop.model.Employee;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class EmployeeData {

    List<Employee> employeeList = new ArrayList<>();

    @PostConstruct
    public void init() {
        employeeList.add(new Employee(1, "John Doe", "Engineering", 75000.0));
        employeeList.add(new Employee(2, "Jane Smith", "Marketing", 65000.0));
        employeeList.add(new Employee(3, "Mike Johnson", "Sales", 70000.0));
        employeeList.add(new Employee(4, "Emily Davis", "HR", 60000.0));
    }

    public List<Employee> getAllEmployees() {
        return employeeList;
    }

    public Employee getEmployeeById(int id) {
        return employeeList.stream()
                .filter(emp -> emp.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void addEmployee(Employee employee) {
        employeeList.add(employee);
    }

}
