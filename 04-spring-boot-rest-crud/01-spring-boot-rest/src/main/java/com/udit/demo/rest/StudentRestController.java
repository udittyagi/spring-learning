package com.udit.demo.rest;

import com.udit.demo.entity.Student;
import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentRestController {

    private List<Student> students;

    //Bean Lifecycle hook, will run only once after bean construction
    @PostConstruct
    public void constructStudentData() {
        students = new ArrayList<>();
        students.add(new Student("John", "Doe"));
        students.add(new Student("Mary", "Paul"));
        students.add(new Student("Henry", "Christ"));
    }

    @GetMapping("/students")
    public List<Student> getStudents() {
        return students;
    }

    @GetMapping("/students/{studentId}")
    public Student getStudentById(@PathVariable int studentId) {
        if(studentId < 0 || studentId >= students.size() ) {
            throw new StudentNotFoundException("Student Not Found : " + studentId);
        }
        return students.get(studentId);
    }

//    Below we are doing exception handling locally in controller --> Moved this code to global
//    exception handling StudentGlobalExceptionHandler
//    @ExceptionHandler
//    public ResponseEntity<StudentErrorResponse> handleException(StudentNotFoundException exc) {
//        StudentErrorResponse response = new StudentErrorResponse();
//        response.setStatus(HttpStatus.NOT_FOUND.value());
//        response.setMessage(exc.getMessage());
//        response.setTimeStamp(System.currentTimeMillis());
//
//        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
//    }
//
//    @ExceptionHandler
//    public ResponseEntity<StudentErrorResponse> handleException(Exception exc) {
//        StudentErrorResponse response = new StudentErrorResponse();
//        response.setStatus(HttpStatus.BAD_REQUEST.value());
//        response.setMessage(exc.getMessage());
//        response.setTimeStamp(System.currentTimeMillis());
//
//        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
//    }
}
