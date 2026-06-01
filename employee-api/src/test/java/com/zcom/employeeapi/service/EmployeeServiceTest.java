package com.zcom.employeeapi.service;

import com.zcom.employeeapi.dto.EmployeeRequest;
import com.zcom.employeeapi.entity.Employee;
import com.zcom.employeeapi.exception.EmployeeNotFoundException;
import com.zcom.employeeapi.repository.EmployeeRepository;

import org.junit.jupiter.api.BeforeEach;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EmployeeServiceTest {

    @Mock
    private EmployeeRepository repository;

    @InjectMocks
    private EmployeeService service;

    @BeforeEach
    void setup() {

        MockitoAnnotations.openMocks(this);
    }
}