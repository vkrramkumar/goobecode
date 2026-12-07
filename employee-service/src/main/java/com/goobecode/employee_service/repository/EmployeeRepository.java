package com.goobecode.employee_service.repository;

import com.goobecode.employee_service.model.Employee;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static java.util.stream.Collectors.toList;

@Repository
public class EmployeeRepository {

    private final Logger log = LoggerFactory.getLogger(EmployeeRepository.class);

    private final List<Employee> employees = new ArrayList<>();
    public List<Employee> getEmployees() {
        log.info("Employees Details");
        return employees;
    }
    public void addEmployee(Employee employee) {
        log.info("Employee Added");
        employees.add(employee);
    }
    public Employee getEmployee(int id) {
        log.info("Employee Found");
        return employees.stream().filter(a->a.id()==id).findFirst().orElse(null);
    }

    public List<Employee> getAllEmployees() {
        log.info("All Employees Details");
        return employees;
    }

    public List<Employee> getEmployeesByDepartment(Long departmentId) {
        log.info("Employees By Department");
        return employees.stream()
                .filter(a->a.departmentId().equals(departmentId))
                .toList();
    }

}
