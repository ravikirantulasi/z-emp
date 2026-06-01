package com.zcom.employeeapi.async;

import com.zcom.employeeapi.dto.DashboardResponse;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class EmployeeAsyncService {
    public DashboardResponse getDashboard() {


    long start = System.currentTimeMillis();

    CompletableFuture<String> employeeFuture =
            CompletableFuture.supplyAsync(
                    this::fetchEmployee);

    CompletableFuture<String> salaryFuture =
            CompletableFuture.supplyAsync(
                    this::fetchSalary);

    CompletableFuture<String> attendanceFuture =
            CompletableFuture.supplyAsync(
                    this::fetchAttendance);

    CompletableFuture.allOf(
            employeeFuture,
            salaryFuture,
            attendanceFuture
    ).join();

    long end = System.currentTimeMillis();

    System.out.println("Total Time = " + (end - start));

    return new DashboardResponse(
            employeeFuture.join(),
            salaryFuture.join(),
            attendanceFuture.join()
    );
}

    private String fetchEmployee() {

    System.out.println(
        "Employee Thread = "
        + Thread.currentThread().getName());

    sleep();

    return "Ravi";
}

private String fetchSalary() {

    System.out.println(
        "Salary Thread = "
        + Thread.currentThread().getName());

    sleep();

    return "50000";
}

private String fetchAttendance() {

    System.out.println(
        "Attendance Thread = "
        + Thread.currentThread().getName());

    sleep();

    return "95%";
}

private void sleep() {

    try {
        Thread.sleep(2000);
    } catch (InterruptedException e) {
        throw new RuntimeException(e);
    }
}

}