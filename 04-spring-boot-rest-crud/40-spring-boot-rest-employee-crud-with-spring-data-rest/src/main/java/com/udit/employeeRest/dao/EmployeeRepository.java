package com.udit.employeeRest.dao;

import com.udit.employeeRest.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.stereotype.Repository;

//@Repository
@RepositoryRestResource(path="members") // Now this entity will be access by /members instead of /employees
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    // No need to do anything all the methods which we wrote in DAO are given by default
}
