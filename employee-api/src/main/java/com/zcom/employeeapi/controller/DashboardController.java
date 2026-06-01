package com.zcom.employeeapi.controller;

import com.zcom.employeeapi.async.EmployeeAsyncService;
import com.zcom.employeeapi.dto.DashboardResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DashboardController {

    private final EmployeeAsyncService service;

    public DashboardController(
            EmployeeAsyncService service) {

        this.service = service;
    }

    @GetMapping("/dashboard")
    public DashboardResponse getDashboard() {

        return service.getDashboard();
    }
}