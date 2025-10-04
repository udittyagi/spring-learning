package com.udit.jdbcDemo;

import com.udit.jdbcDemo.dao.StudentDAO;
import com.udit.jdbcDemo.entity.Student;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class JdbcDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(JdbcDemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(StudentDAO studentDAO) {
		return (runner) -> {
//			createStudent(studentDAO);
			createMultipleStudents(studentDAO);
//			readStudent(studentDAO);
//			fetchAllStudents(studentDAO);
//			fetchStudentByFirstName(studentDAO);
//			updateStudent(studentDAO);
//			deleteStudent(studentDAO);
//			deleteAllStudents(studentDAO);
		};
	}

	public void createStudent(StudentDAO studentDAO) {
		System.out.println("DEBUG :: Creating a new Student");
		Student tempStudent = new Student("Isha", "Tyagi", "Isha.t@gmail.com");

		System.out.println("DEBUG ::  Saving Student");
		studentDAO.save(tempStudent);

		System.out.println("DEBUG :: StudentId");
		System.out.println("Student Id : " +  tempStudent.getId());
	}

	public void createMultipleStudents(StudentDAO studentDAO) {
		System.out.println("DEBUG :: Creating multiple Students");
		Student[] students = {
				new Student("John", "Doe", "john.d@gmail.com"),
				new Student("Mary", "Martha", "Mary.m@gmail.com"),
				new Student("Arnold", "Pinto", "arnold.a@gmail.com")

		};

		for(Student student: students) {
			studentDAO.save(student);
		}
	}

	public void readStudent(StudentDAO studentDAO) {
		System.out.println("DEBUG :: Reading Student with Id");
		Student student = studentDAO.findById(2);
		System.out.println("DEBUG :: Student :: " + student);
	}

	public void fetchAllStudents(StudentDAO studentDAO) {
		System.out.println("DEBUG :: Fetch All Students");
		List<Student> students = studentDAO.findAll();

		for(Student student : students) {
			System.out.println(student);
		}
	}

	public void fetchStudentByFirstName(StudentDAO studentDAO) {
		System.out.println("DEBUG :: Fetch student by first name");
		List<Student> students = studentDAO.findByFirstName("Udit");

		for(Student student: students) {
			System.out.println(students);
		}
	}

	public void updateStudent(StudentDAO studentDAO) {
		System.out.println("DEBUG :: Updating student");

		Student student = studentDAO.findById(2);

		student.setFirstName("John");

		studentDAO.update(student);

		System.out.println("DEBUG :: Updated student :: " + student);
	}

	public void deleteStudent(StudentDAO studentDAO) {
		System.out.println("DEBUG :: Deleting Student");
		studentDAO.delete(3);
	}

	public void deleteAllStudents(StudentDAO studentDAO) {
		System.out.println("DEBUG :: Deleting All Students");
		int numOfRowsDeleted = studentDAO.deleteAll();
		System.out.println("DEBUG :: Num of students deleted :: " + numOfRowsDeleted);
	}
}
