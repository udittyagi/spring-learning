package com.udit.employeeRest.dao;

import com.udit.employeeRest.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    // No need to do anything all the methods which we wrote in DAO are given by default
}
