package com.example.employee.service;

import com.example.employee.entity.Employee;
import java.util.List;

public interface EmployeeService {

    Employee saveEmployee(Employee employee);

    List<Employee> getAllEmployees();

    List<Employee> findEmployeesByDepartmentAndSalary(String department, double salary);

    List<Employee> getTop3HighestPaidEmployees();
}