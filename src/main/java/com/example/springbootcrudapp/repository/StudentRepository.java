package com.example.springbootcrudapp.repository;


import com.example.springbootcrudapp.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;


public interface StudentRepository extends JpaRepository<Student, Long> {

}