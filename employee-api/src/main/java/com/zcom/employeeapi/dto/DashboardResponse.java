package com.zcom.employeeapi.dto;

public class DashboardResponse {

    private String employee;
    private String salary;
    private String attendance;

    public DashboardResponse(
            String employee,
            String salary,
            String attendance) {

        this.employee = employee;
        this.salary = salary;
        this.attendance = attendance;
    }

    public String getEmployee() {
        return employee;
    }

    public String getSalary() {
        return salary;
    }

    public String getAttendance() {
        return attendance;
    }
}