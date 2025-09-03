package com.example.Emplyoee_Management_System.repository;

import com.example.Emplyoee_Management_System.Model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
