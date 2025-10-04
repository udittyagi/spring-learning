package com.udit.springPagination.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.udit.springPagination.exception.EmployeeNotFoundException;
import com.udit.springPagination.model.Employee;
import com.udit.springPagination.repository.EmployeeRepository;
import com.udit.springPagination.specification.EmployeeSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService{
    private EmployeeRepository employeeRepository;
    private ObjectMapper objectMapper;

    @Autowired
    public EmployeeServiceImpl(EmployeeRepository employeeRepository, ObjectMapper objectMapper) {
        this.employeeRepository = employeeRepository;
        this.objectMapper = objectMapper;
    }

    @Override
    public List<Employee> findAll(PageRequest pageRequest, String search) {
//        Here we are searching based on search params only for firstName, lets say we have
//        to search in both firstName and lastName and return the results from both, for that we
//        will use JPA Specifications (in specification folder)
//        --------------------------------------------
//        if(search == null) {
//            return employeeRepository.findAll(pageRequest).getContent();
//        }
//        return employeeRepository.findByFirstName(search, pageRequest).getContent();
        return employeeRepository.findAll(EmployeeSpecification.nameContains(search), pageRequest).getContent();
    }

    @Override
    public List<Employee> findByFirstName(String firstName, PageRequest pageRequest) {
        return employeeRepository.findByFirstName(firstName, pageRequest).toList();
    }

    @Override
    public Employee findById(Integer id) {
        Optional<Employee> dbResponse = employeeRepository.findById(id);
        return dbResponse.orElse(null);
    }

    @Override
    public Employee save(Employee employee) {
        return employeeRepository.save(employee);
    }

    @Override
    public void deleteById(Integer id) {
        Optional<Employee> dbResponse = employeeRepository.findById(id);
        if(dbResponse.isPresent()) {
            employeeRepository.deleteById(id);

        } else {
            throw new EmployeeNotFoundException("Cannot find employee - " + id);
        }
    }

    @Override
    public Employee updatePartial(Integer employeeId, Map<String, Object> patchUpdates) {
        Optional<Employee> dbResponse = employeeRepository.findById(employeeId);
        if(dbResponse.isPresent()) {
            return employeeRepository.save(applyPartialUpdate(dbResponse.get(), patchUpdates));
        } else {
            throw new EmployeeNotFoundException("Cannot find employee - " + employeeId);
        }
    }

    Employee applyPartialUpdate(Employee employee, Map<String, Object> patchUpdates) {
        ObjectNode employeeNode = objectMapper.convertValue(employee, ObjectNode.class);
        ObjectNode partialNode = objectMapper.convertValue(patchUpdates, ObjectNode.class);

        employeeNode.setAll(partialNode);

        return objectMapper.convertValue(employeeNode, Employee.class);
    }
}
