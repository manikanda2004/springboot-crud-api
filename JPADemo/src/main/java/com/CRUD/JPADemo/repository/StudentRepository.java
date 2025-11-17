package com.CRUD.JPADemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.CRUD.JPADemo.model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer>{

}
