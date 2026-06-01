package com.zcom.employeeapi.controller;

import com.zcom.employeeapi.dto.EmployeeRequest;
import com.zcom.employeeapi.entity.Employee;
import com.zcom.employeeapi.service.EmployeeService;    

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(
            EmployeeService service) {

        this.service = service;
    }

    
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Employee create(
            @Valid
            @RequestBody
            EmployeeRequest request) {

        return service.create(request);
    }

    
    @GetMapping("/{id}")
    public Employee getById(
            @PathVariable Long id) {

        return service.getById(id);
    }

    
    @GetMapping
    public List<Employee> getAll() {

        return service.getAll();
    }

    
    @PutMapping("/{id}")
    public Employee update(
            @PathVariable Long id,

            @Valid
            @RequestBody
            EmployeeRequest request) {

        return service.update(id, request);
    }

    
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(
            @PathVariable Long id) {

        service.delete(id);
    }
}