package com.udit.springPagination.specification;

import com.udit.springPagination.model.Employee;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;

public class EmployeeSpecification {

    public static Specification<Employee> firstNameContains(String search) {
        return (root, query, criteriaBuilder) -> {
            if(search == null || search.isEmpty()) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.like(root.get("firstName"), "%" + search + "%");
        };
    }

    public static Specification<Employee> lastNameContains(String search) {
        return (root, query, criteriaBuilder) -> {
            if(search == null || search.isEmpty()) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.like(root.get("lastName"), "%" + search + "%");
        };
    }

    public static Specification<Employee> emailContains(String search) {
        return (root, query, criteriaBuilder) -> {
            if(search == null || search.isEmpty()) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.like(root.get("email"), "%" + search + "%");
        };
    }

    public static Specification<Employee> hasDepartment(String search) {
        return (root, query, criteriaBuilder) -> {
            if(search == null || search.isEmpty()) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.equal(root.get("dept"), search);
        };
    }

    public static Specification<Employee> hasId(Long id) {
        return (root, query, criteriaBuilder) -> {
            if(id == null) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.equal(root.get("id"), id);
        };
    }

    public static Specification<Employee> nameContains(String search) {
        return EmployeeSpecification.firstNameContains(search).or(EmployeeSpecification.lastNameContains(search));
    }

//    allOf is used for 'and' specification and anyOf for 'or' specification
    public static Specification<Employee> searchEmployee(Long id, String firstName, String lastName, String email, String department) {
        return Specification.allOf(
                hasId(id),
                firstNameContains(firstName),
                lastNameContains(lastName),
                emailContains(email),
                hasDepartment(department)
        );
    }
}
