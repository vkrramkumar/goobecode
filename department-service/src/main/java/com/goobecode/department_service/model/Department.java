package com.goobecode.department_service.model;

import java.util.ArrayList;
import java.util.List;

public class Department
{
    private Long id;
    private String name;
    public Department(Long id, String name)
    {
        this.id = id;
        this.name = name;
    }

    public List<Employee> getEmployee() {
        return employee;
    }

    public void setEmployee(List<Employee> employee) {
        this.employee = employee;
    }

    public List<Employee> employee=new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}
