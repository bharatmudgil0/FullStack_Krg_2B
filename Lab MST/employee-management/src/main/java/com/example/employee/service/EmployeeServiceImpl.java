package com.example.employee.service;

import com.example.employee.entity.Employee;
import com.example.employee.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public List<Employee> findEmployeesByDepartmentAndSalary(String department, double salary) {
        return employeeRepository.findByDepartmentAndSalaryGreaterThan(department, salary);
    }

    @Override
    public List<Employee> getTop3HighestPaidEmployees() {
        return employeeRepository.findTop3ByOrderBySalaryDesc();
    }
}