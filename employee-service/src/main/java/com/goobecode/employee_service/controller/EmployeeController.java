package com.goobecode.employee_service.controller;

import com.goobecode.employee_service.model.Employee;
import com.goobecode.employee_service.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeRepository employeeRepository;

    @PostMapping
    public Employee addEmployee(@RequestBody Employee employee) {
        employeeRepository.addEmployee(employee);
        return employee;
    }

    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeRepository.getAllEmployees();
    }

    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable Integer id) {
        return employeeRepository.getEmployee(id);
    }

    @GetMapping("/depatment/{id}")
    public List<Employee> getEmployees(@PathVariable Long id) {
        return employeeRepository.getEmployeesByDepartment(id);
    }
}
