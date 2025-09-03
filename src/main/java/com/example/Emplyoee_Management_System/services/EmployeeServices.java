package com.example.Emplyoee_Management_System.services;
import com.example.Emplyoee_Management_System.Model.Employee;
import com.example.Emplyoee_Management_System.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.Service;

import java.util.*;

@Service

public class EmployeeServices {
    @Autowired
    private EmployeeRepository employeeRepository;

    public Employee createEmployee (Employee employee){
        return employeeRepository.save(employee);
    }
    public List<Employee> getAllEmployees(){
        return employeeRepository.findAll();
    }
    public Optional<Employee> getEmployeeById(Long id){
        return employeeRepository.findById(id);
    }
    public Employee updateEmployee(Long id, Employee employee) {
        Optional<Employee> existingEmployee = employeeRepository.findById(id);
        if (existingEmployee.isPresent()) {
            Employee updatedEmployee = existingEmployee.get();
            updatedEmployee.setFirstName(employee.getFirstName());
            updatedEmployee.setLastName(employee.getLastName());
            updatedEmployee.setEmail(employee.getEmail());
            updatedEmployee.setDepartment(employee.getDepartment());
            updatedEmployee.setSalary(employee.getSalary());
            return employeeRepository.save(updatedEmployee);
        }
        throw new RuntimeException("Employee not found with id: " + id);
    }
    public void deleteEmployee(Long id){
        employeeRepository.deleteById(id);
    }
}
