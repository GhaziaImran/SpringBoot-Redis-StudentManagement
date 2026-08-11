package com.example.springbootcrudapp.service;

import com.example.springbootcrudapp.entity.Student;
import com.example.springbootcrudapp.repository.StudentRepository;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // ==========================================
    // GET ALL STUDENTS
    // Redis Cache: students
    // ==========================================
    @Cacheable(value = "students")
    public List<Student> getAllStudents() {

        System.out.println("Fetching students from MySQL...");

        return studentRepository.findAll();
    }

    // ==========================================
    // CREATE STUDENT
    // ==========================================
    @CacheEvict(value = "students", allEntries = true)
    public Student addStudent(Student student) {

        System.out.println("Adding student to MySQL...");

        return studentRepository.save(student);
    }

    // ==========================================
    // GET STUDENT BY ID
    // Redis Cache: student
    // ==========================================
    @Cacheable(value = "student", key = "#id")
    public Student getStudentById(Long id) {

        System.out.println("Fetching student from MySQL with ID: " + id);

        return studentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Student not found with ID: " + id));
    }

    // ==========================================
    // UPDATE STUDENT
    // ==========================================
    @CachePut(value = "student", key = "#id")
    @CacheEvict(value = "students", allEntries = true)
    public Student updateStudent(Long id, Student student) {

        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Student not found with ID: " + id));

        existingStudent.setName(student.getName());
        existingStudent.setEmail(student.getEmail());
        existingStudent.setCourse(student.getCourse());

        return studentRepository.save(existingStudent);
    }

    // ==========================================
    // DELETE STUDENT
    // ==========================================
    @CacheEvict(value = {"students", "student"}, allEntries = true)
    public void deleteStudent(Long id) {

        studentRepository.deleteById(id);
    }
}