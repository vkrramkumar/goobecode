package com.goobecode.department_service.controller;

import com.goobecode.department_service.client.EmployeeClient;
import com.goobecode.department_service.model.Department;
import com.goobecode.department_service.repository.DepartmentRepository;
import jakarta.ws.rs.POST;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/department")
public class DepartmentController {
    private static final Logger logger = LoggerFactory.getLogger(DepartmentController.class);

    @Autowired
    private DepartmentRepository repository;

    @Autowired
    private EmployeeClient employeeClient;

    @PostMapping
    public Department addDepartment(@RequestBody Department department) {
        logger.info("Add Department: {}", department);
        return repository.addDepartment(department);
    }

    @GetMapping
    public List<Department> getAllDepartments() {
        logger.info("Get All Departments");
        return repository.findAllDepartments();

    }

    @GetMapping("/{id}")
    public Department getDepartmentById(@PathVariable Long id) {
        logger.info("Get Department by ID: {}", id);
        return repository.getDepartment(id);
    }

    @GetMapping("/with-employees")
    public List<Department> getAllWithEmployees() {
        logger.info("Get All Departments with Employees");
        List<Department> departments = repository.findAllDepartments();
        departments.forEach(department -> department.setEmployee(employeeClient.findByDepartmentId(department.getId())));
        return departments;

    }

}
