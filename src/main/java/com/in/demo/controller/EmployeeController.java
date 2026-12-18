package com.in.demo.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.RequestMapping;

import com.in.demo.model.Employee;
import com.in.demo.repository.EmployeRepository;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@Controller
public class EmployeeController {

    @Autowired
    EmployeRepository employeeRepository;

    @RequestMapping("/home")
    public String home() {

        System.out.println("Home page" + LocalDateTime.now());

        return "index.jsp";
    }

    @RequestMapping("/addEmp")
    public String createEmployee(Employee employee) {

        employeeRepository.save(employee);

        return "index.jsp";
    }
}
