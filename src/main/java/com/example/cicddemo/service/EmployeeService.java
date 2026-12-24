package com.example.cicddemo.service;

import com.example.cicddemo.entity.Employee;
import com.example.cicddemo.reposisotry.EmployeeReposistory;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    private EmployeeReposistory employeeReposistory;

    public EmployeeService(EmployeeReposistory employeeReposistory) {
        this.employeeReposistory = employeeReposistory;
    }

    public void saveEmployee(Employee emp) {

        employeeReposistory.save(emp);

    }


}
