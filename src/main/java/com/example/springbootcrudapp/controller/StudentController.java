package com.example.springbootcrudapp.controller;


import com.example.springbootcrudapp.entity.Student;
import com.example.springbootcrudapp.repository.StudentRepository;

import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/students")
@CrossOrigin(origins = "*")
public class StudentController {


    private final StudentRepository studentRepository;


    public StudentController(StudentRepository studentRepository) {

        this.studentRepository = studentRepository;

    }



    // GET ALL STUDENTS
    @GetMapping
    public List<Student> getAllStudents(){

        return studentRepository.findAll();
    }



    // CREATE STUDENT
    @PostMapping
    public Student createStudent(@RequestBody Student student){

        return studentRepository.save(student);
    }



    // GET STUDENT BY ID
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id){

        return studentRepository.findById(id).orElse(null);
    }



    // UPDATE STUDENT
    @PutMapping("/{id}")
    public Student updateStudent(
            @PathVariable Long id,
            @RequestBody Student student){


        Student existingStudent =
                studentRepository.findById(id).orElse(null);


        if(existingStudent != null){

            existingStudent.setName(student.getName());
            existingStudent.setEmail(student.getEmail());
            existingStudent.setCourse(student.getCourse());


            return studentRepository.save(existingStudent);
        }


        return null;
    }




    // DELETE STUDENT
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id){

        studentRepository.deleteById(id);

        return "Student Deleted Successfully";
    }


}