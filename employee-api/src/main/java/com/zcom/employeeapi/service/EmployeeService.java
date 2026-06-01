package com.zcom.employeeapi.service;

import com.zcom.employeeapi.dto.EmployeeRequest;
import com.zcom.employeeapi.entity.Employee;
import com.zcom.employeeapi.exception.EmployeeNotFoundException;
import com.zcom.employeeapi.repository.EmployeeRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(
            EmployeeRepository repository) {

        this.repository = repository;
    }

    public Employee create(
            EmployeeRequest request) {

        Employee employee = new Employee();

        employee.setName(request.getName());
        employee.setEmail(request.getEmail());
        employee.setAge(request.getAge());

        return repository.save(employee);
    }

    public Employee getById(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new EmployeeNotFoundException(
                                "Employee not found"));
    }

    public List<Employee> getAll() {
        return repository.findAll();
    }

    public Employee update(
            Long id,
            EmployeeRequest request) {

        Employee employee = getById(id);

        employee.setName(request.getName());
        employee.setEmail(request.getEmail());
        employee.setAge(request.getAge());

        return repository.save(employee);
    }

    public void delete(Long id) {

        Employee employee = getById(id);

        repository.delete(employee);
    }
}