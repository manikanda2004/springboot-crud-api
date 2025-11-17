package com.CRUD.JPADemo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.CRUD.JPADemo.model.Student;
import com.CRUD.JPADemo.service.StudentService;

@RestController
public class StudentController {
	@Autowired
	StudentService ss;
	@GetMapping("/students")
	public List<Student> getAllStudent(){
		return ss.getallstudent();
	}
	
	@PostMapping("/students")
	public String AddStudent(@RequestBody Student s) {
		ss.AddStudent(s);
		return "Student added";
	}
	
	@GetMapping("/students/{id}")
	public Student getStudent(@PathVariable int id) {
		return ss.getStudent(id);
	}
	
	@PutMapping("/students")
	public String UpdateStudent(@RequestBody Student s) {
		ss.UpdateStudent(s);
		return "updated..";
	}
	
	@DeleteMapping("/student/{id}")
	public String DeleteStudent(@PathVariable int id) {
		ss.DeleteStudent(id);
		return "Deleted...";
	}
	
	@DeleteMapping("/student/all")
	public String DeleteAll() {
		ss.DeleteAll();
		return "Deleted all records";
	}
}
