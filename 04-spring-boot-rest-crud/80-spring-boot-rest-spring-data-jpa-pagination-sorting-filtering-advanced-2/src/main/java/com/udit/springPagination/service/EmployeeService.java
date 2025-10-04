package com.udit.springPagination.service;

import com.udit.springPagination.model.Employee;
import org.springframework.data.domain.PageRequest;

import java.util.List;
import java.util.Map;

public interface EmployeeService {
    List<Employee> findAll(PageRequest pageRequest, Long id, String firstName, String lastName, String email, String department);
    List<Employee> findByFirstName(String firstName, PageRequest pageRequest);
    Employee findById(Integer id);
    Employee save(Employee employee);
    void deleteById(Integer id);
    Employee updatePartial(Integer employeeId, Map<String, Object>patchUpdates);
}
