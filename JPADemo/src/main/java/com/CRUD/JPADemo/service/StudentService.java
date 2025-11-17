package com.CRUD.JPADemo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.CRUD.JPADemo.model.Student;
import com.CRUD.JPADemo.repository.StudentRepository;

@Service
public class StudentService {
	 @Autowired
     StudentRepository sr;
	 public List<Student> getallstudent(){
		return  sr.findAll();	
	 }
	 public void AddStudent(Student s) {
		sr.save(s);
		
	 }
	 public Student getStudent(int id) {
		return sr.findById(id).orElse(new Student());
	 }
	 public void UpdateStudent(Student s) {
		sr.save(s);
		
	 }
	 public void DeleteStudent(int id) {
		sr.deleteById(id);
		
	 }
	 public void DeleteAll() {
		sr.deleteAll();
		
	 }
     
}
