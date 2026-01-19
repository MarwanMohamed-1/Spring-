package com.example.demo;

import com.example.demo.DAO.StudentDAO;
import com.example.demo.Entity.Student;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class DemoApplication {
	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}
	@Bean
	public CommandLineRunner commandLineRunner(StudentDAO studentDAO){
		return runner -> {
//			createStudent(studentDAO);
//			createMultipleStudents(studentDAO);
//			readStudent(studentDAO);
//			queryForStudents(studentDAO);
//			queryForStudentsByLastName(studentDAO);
//			updateStudent(studentDAO);
//			deleteStudent(studentDAO);
			deleteAllStudents(studentDAO);
		};
	}

	private void deleteAllStudents(StudentDAO studentDAO) {
		int numberOfRowsDeleted = studentDAO.deleteAll();
		System.out.println("Numbers of rows deleted:"+numberOfRowsDeleted);
	}

	private void deleteStudent(StudentDAO studentDAO) {
		long id = 5;
		//retrieve student
		studentDAO.findById(5);
		studentDAO.delete(id);
	}

	private void updateStudent(StudentDAO studentDAO) {
		long studentId = 4;
		//retrieving the student
		Student theStudent = studentDAO.findById(studentId);

		//display student before update
		System.out.println("Student before Update" + theStudent);
		//Updating the student
		theStudent.setFirstname("treika");
		theStudent.setEmail("treikaEMAIL");
		studentDAO.update(theStudent);
		System.out.println("Student after Update" + theStudent);
		System.out.println(theStudent);
	}

	private void queryForStudentsByLastName(StudentDAO studentDAO) {
		List<Student> studentList = studentDAO.findByLastName("zaki");
		for (Student s : studentList){
			System.out.println(s);
		}
	}

	private void queryForStudents(StudentDAO studentDAO) {
		List<Student> studentList= studentDAO.findAll();
		for (Student s : studentList){
			System.out.println(s);
		}
	}

	private void readStudent(StudentDAO studentDAO) {
		//creating new student
		System.out.println("Creating new student");
		Student s = new Student("shennawy","Mohamed","emai;l");

		//saving the student
		System.out.println("saving the student");
		studentDAO.save(s);

		//show student id
		System.out.println("student id is :"+s.getId());

		//display student
		System.out.println("Read student");
		Student mine = studentDAO.findById(s.getId());

		mine.toString();
	}

	private void createMultipleStudents(StudentDAO studentDAO) {
		//creating the students
		System.out.println("Creating 3 students");
		Student temp1 = new Student("marmoush","omar","marmosh email");
		Student temp2 = new Student("shika","shika","shika email");
		Student temp3 = new Student("amr","zaki","amr zaki email");

		//saving the students
		System.out.println("saving the 3 students");
		studentDAO.save(temp1);
		studentDAO.save(temp2);
		studentDAO.save(temp3);
	}

	private void createStudent(StudentDAO studentDAO) {
		// create the student object
		System.out.println("Creating new student");
		Student tempstudent = new Student("Marwan","Mohamed","marwanelmared11@gmail.com");

		//save the student object
		System.out.println("Saving the student object");
		studentDAO.save(tempstudent);

		//display the id of the saved student
		System.out.println("Saved student generated id is "+ tempstudent.getId());
	}
}
