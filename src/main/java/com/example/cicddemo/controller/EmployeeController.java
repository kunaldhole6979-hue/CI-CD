package com.example.cicddemo.controller;

import com.example.cicddemo.entity.Employee;
import com.example.cicddemo.service.EmployeeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {

    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }


    @GetMapping("/get")
    public String msg(){
        return "Welcome to Springboot Project";
    }


    @PostMapping("/post")
    public void postEmployee(@RequestBody Employee employee) {
        employeeService.saveEmployee(employee);
    }
}
