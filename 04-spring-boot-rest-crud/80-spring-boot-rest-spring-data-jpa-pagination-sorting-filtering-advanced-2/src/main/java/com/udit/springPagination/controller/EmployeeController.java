package com.udit.springPagination.controller;

import com.udit.springPagination.model.Employee;
import com.udit.springPagination.service.EmployeeService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public List<Employee> findAll(
                @RequestParam(required = false, defaultValue = "1") int page,
                @RequestParam(required = false, defaultValue = "10") int limit,
                @RequestParam(required = false, defaultValue = "id") String sortKey,
                @RequestParam(required = false, defaultValue = "ASC") String sortDir,
                @RequestParam(required = false) Long id,
                @RequestParam(required = false) String firstName,
                @RequestParam(required = false) String lastName,
                @RequestParam(required = false) String email,
                @RequestParam(required = false) String dept) {

        Sort sort = null;
        if(sortDir.equals("DESC")) {
            sort = Sort.by(Sort.Direction.DESC, sortKey);
        } else {
            sort = Sort.by(Sort.Direction.ASC, sortKey);
        }

        PageRequest pageRequest = PageRequest.of(page - 1, limit, sort);

        return employeeService.findAll(pageRequest, id, firstName, lastName, email, dept);
    }

    @GetMapping("/{employeeId}")
    public Employee findById(@PathVariable int employeeId) {
        return employeeService.findById(employeeId);
    }

    @PostMapping
    public Employee save(@RequestBody Employee employee) {
        employee.setId(0);
        return employeeService.save(employee);
    }

    @PutMapping
    public Employee update(@RequestBody Employee employee) {
        return employeeService.save(employee);
    }

    @PatchMapping("/{employeeId}")
    public Employee updatePartial(@PathVariable int employeeId, @RequestBody Map<String, Object> patchUpdate) {
        return employeeService.updatePartial(employeeId, patchUpdate);
    }

    @DeleteMapping("/{employeeId}")
    public ResponseEntity<Map<String, String>> delete(@PathVariable int employeeId) {
        Map<String, String> map = new HashMap<>();
        employeeService.deleteById(employeeId);
        map.put("message", "Deleted Employee - " + employeeId);
        return new ResponseEntity<>(map, HttpStatus.OK);
    }
}
