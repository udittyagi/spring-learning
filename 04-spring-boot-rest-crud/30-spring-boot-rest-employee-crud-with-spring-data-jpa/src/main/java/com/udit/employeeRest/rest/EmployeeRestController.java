package com.udit.employeeRest.rest;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.udit.employeeRest.entity.Employee;
import com.udit.employeeRest.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class EmployeeRestController {
    private EmployeeService employeeService;
    private ObjectMapper objectMapper;

    @Autowired
    public EmployeeRestController(EmployeeService employeeService, ObjectMapper objectMapper) {
        this.employeeService = employeeService;
        this.objectMapper = objectMapper;
    }

    @GetMapping("/employees")
    public List<Employee> findAll() {
        return employeeService.findAll();
    }

    @GetMapping("/employees/{employeeId}")
    public Employee findById(@PathVariable int employeeId) {
        Employee employee = employeeService.findById(employeeId);
        if(employee == null) {
            throw new RuntimeException("Employee Not found : Id - " + employeeId);
        }
        return employee;
    }

    @PostMapping("/employees")
    public Employee save(@RequestBody Employee employee) {
        // Reset the id to 0 if id is int or to null if id is of type Integer
        // To force save a new entity
        System.out.println("DEBUG :: POST :: Incoming Employee :: " + employee);
        employee.setId(0);
        return employeeService.save(employee);
    }

    @PutMapping("/employees")
    public Employee update(@RequestBody Employee employee) {
        System.out.println("DEBUG :: PUT :: Incoming Employee :: " + employee);
        return employeeService.save(employee);
    }

    @PatchMapping("/employees/{employeeId}")
    public Employee partialUpdate(@PathVariable int employeeId, @RequestBody Map<String, Object> patchUpdates) {
        System.out.println("DEBUG :: PATCH :: INCOMING EMPLOYEE" + patchUpdates);
        Employee dbEmployee = employeeService.findById(employeeId);

        if(dbEmployee == null) {
            throw new RuntimeException("Employee Not found with ID : " + employeeId);
        }

        if(patchUpdates.containsKey("id")) {
            throw new RuntimeException("Employee id is not allowed in request body : " + employeeId);
        }
        
        Employee mergeEmployee = apply(dbEmployee, patchUpdates);
        return employeeService.save(mergeEmployee);
    }

    @DeleteMapping("/employees/{employeeId}")
    public ResponseEntity<Map<String, String>> deleteEmployee(@PathVariable int employeeId) {
        // Find Employee
        Employee employee = employeeService.findById(employeeId);

        if(employee == null) {
            throw new RuntimeException("Employee not found with Id : " + employeeId);
        }

        employeeService.deleteById(employeeId);
        Map<String, String> map = new HashMap<>();
        map.put("message", "Employee Deleted with id - " + employeeId);
        return new ResponseEntity<>(map, HttpStatus.OK);
    }

    private Employee apply(Employee dbEmployee, Map<String, Object> patchUpdates) {
        // Convert employee object to json object node
        ObjectNode employeeNode = objectMapper.convertValue(dbEmployee, ObjectNode.class);
        System.out.println("DEBUG :: employeeNode :: " + employeeNode);

        // Convert partial employee to json object node
        ObjectNode patchUpdateNode = objectMapper.convertValue(patchUpdates, ObjectNode.class);
        System.out.println("DEBUG :: patchUpdateNode :: " + patchUpdateNode);
        // merge the patch update node to employee node
        employeeNode.setAll(patchUpdateNode);

        System.out.println("DEBUG :: mergeNode :: " + employeeNode);

        // Convert back the updated employee node to employee object and return
        return objectMapper.convertValue(employeeNode, Employee.class);
    }

}
