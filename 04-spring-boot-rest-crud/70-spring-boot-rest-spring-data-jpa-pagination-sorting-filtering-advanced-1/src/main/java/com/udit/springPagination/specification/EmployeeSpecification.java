package com.udit.springPagination.specification;

import com.udit.springPagination.model.Employee;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;

public class EmployeeSpecification {

//    public static Specification<Employee> searchInEmployee(String search) {
//        return (root,  query,  criteriaBuilder) -> {
//            if(search == null || search.isEmpty()) {
//                // criteriaBuilder.conjunction(); --> Creates a criteria with zero conjunct
//                return criteriaBuilder.conjunction();
//            }
//
//            ArrayList<Predicate> list = new ArrayList<>();
//            list.add(criteriaBuilder.like(root.get("firstName"), "%" + search + "%"));
//            list.add(criteriaBuilder.like(root.get("lastName"), "%" + search + "%"));
//
//            return criteriaBuilder.or(list.toArray(new Predicate[0]));
//        };
//    }
//
//    We can break above code into more small composable code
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

    public static Specification<Employee> nameContains(String search) {
        return EmployeeSpecification.firstNameContains(search).or(EmployeeSpecification.lastNameContains(search));
    }
}
