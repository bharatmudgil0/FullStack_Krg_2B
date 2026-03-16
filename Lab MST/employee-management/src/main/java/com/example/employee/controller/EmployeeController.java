package com.example.employee.controller;

import com.example.employee.entity.Employee;
import com.example.employee.service.EmployeeService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping
    public Employee addEmployee(@RequestBody Employee employee) {
        return employeeService.saveEmployee(employee);
    }

    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    @GetMapping("/search")
    public List<Employee> findEmployees(@RequestParam String department,
                                        @RequestParam double salary) {
        return employeeService.findEmployeesByDepartmentAndSalary(department, salary);
    }

    @GetMapping("/top3")
    public List<Employee> top3Employees() {
        return employeeService.getTop3HighestPaidEmployees();
    }
}