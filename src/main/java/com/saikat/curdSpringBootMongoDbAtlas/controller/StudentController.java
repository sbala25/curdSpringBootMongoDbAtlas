package com.saikat.curdSpringBootMongoDbAtlas.controller;

import com.saikat.curdSpringBootMongoDbAtlas.model.Student;
import com.saikat.curdSpringBootMongoDbAtlas.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping
    public List<Student> getAllStudent() {
        return studentService.getAllStudent();
    }

    @PostMapping
    public ResponseEntity<?> createStudent(@RequestBody Student student) {
        return studentService.createStudent(student);
    }

    @GetMapping("/{registrationNumber}")
    public ResponseEntity<?> getStudent(@PathVariable String registrationNumber) {
        return studentService.getByRegistrationNumber(registrationNumber);
    }

    @PutMapping
    public ResponseEntity<?> updateStudent(@RequestBody Student student) {

        return studentService.updateStudent(student);
    }

    @DeleteMapping("/{registrationNumber}")
    public ResponseEntity<?> deleteStudent(@PathVariable String registrationNumber) {

        return studentService.deleteStudent(registrationNumber);
    }

}
