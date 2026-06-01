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

    // 1. CREATE
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Employee create(
            @Valid
            @RequestBody
            EmployeeRequest request) {

        return service.create(request);
    }

    // 2. GET BY ID
    @GetMapping("/{id}")
    public Employee getById(
            @PathVariable Long id) {

        return service.getById(id);
    }

    // 3. GET ALL
    @GetMapping
    public List<Employee> getAll() {

        return service.getAll();
    }

    // 4. UPDATE
    @PutMapping("/{id}")
    public Employee update(
            @PathVariable Long id,

            @Valid
            @RequestBody
            EmployeeRequest request) {

        return service.update(id, request);
    }

    // 5. DELETE
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(
            @PathVariable Long id) {

        service.delete(id);
    }
}