package com.saikat.curdSpringBootMongoDbAtlas.service;

import com.saikat.curdSpringBootMongoDbAtlas.model.ErrorResponse;
import com.saikat.curdSpringBootMongoDbAtlas.model.Student;
import com.saikat.curdSpringBootMongoDbAtlas.repo.StudentRepo;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Random;

@Service
public class StudentService {

    @Autowired
    HttpServletRequest request;

    @Autowired
    private StudentRepo studentRepo;

    public List<Student> getAllStudent() {
        return studentRepo.findAll();
    }

    public ResponseEntity<?> createStudent(Student student) {
        if (studentRepo.existsByEmail(student.getEmail())) {
            ErrorResponse errorResponse = new ErrorResponse();
            errorResponse.setMessage("Email Already Exists");
            errorResponse.setError(HttpStatus.CONFLICT.toString());
            errorResponse.setPath(request.getRequestURI());
            errorResponse.setTimestamp(LocalDateTime.now());
            return new ResponseEntity<>(errorResponse ,HttpStatus.CONFLICT);
        }

        student.setRegistrationNumber(generateRegistrationNumber());

        Student newStudent = studentRepo.save(student);
        return new ResponseEntity<>(newStudent, HttpStatus.CREATED);
    }


    public ResponseEntity<?> getByRegistrationNumber(String registrationNumber) {

        Optional<Student> student = studentRepo.findByRegistrationNumber(registrationNumber);
        if (student.isPresent()) {
            return new ResponseEntity<>(student.get(), HttpStatus.OK);
        }
        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.setMessage("The student with ID " + registrationNumber + " could not be found in our system.");
        errorResponse.setError(HttpStatus.NOT_FOUND.toString());
        errorResponse.setPath(request.getRequestURI());
        errorResponse.setTimestamp(LocalDateTime.now());
        return new ResponseEntity<>(errorResponse ,HttpStatus.NOT_FOUND);

    }

    public ResponseEntity<?> updateStudent(Student requestData) {
        System.out.println("Saikat Bala");

        ResponseEntity<?> re = getByRegistrationNumber(requestData.getRegistrationNumber());

        if(re.getStatusCode() != HttpStatus.OK) {
            return re;
        }
        Student updatedStudent;
        try {
            System.out.println("Saikat Bala");
            updatedStudent = studentRepo.save(requestData);
        } catch (DataIntegrityViolationException e) {
            ErrorResponse errorResponse = new ErrorResponse();
            errorResponse.setMessage("Email Already Exists");
            errorResponse.setError(HttpStatus.CONFLICT.toString());
            errorResponse.setPath(request.getRequestURI());
            errorResponse.setTimestamp(LocalDateTime.now());
            return new ResponseEntity<>(errorResponse ,HttpStatus.CONFLICT);
        }

        return new ResponseEntity<>(updatedStudent, HttpStatus.OK);
    }

    public ResponseEntity<?> deleteStudent(String registrationNumber) {

        ResponseEntity<?> re = getByRegistrationNumber(registrationNumber);
        if(re.getStatusCode() != HttpStatus.OK) {
            return re;
        }

        Student student = (Student) re.getBody();

        studentRepo.delete(Objects.requireNonNull(student));
        return new ResponseEntity<>(HttpStatus.OK);
    }

    private String generateRegistrationNumber() {

        Random random = new Random();
        String regNo;

        do {
            regNo = "REG" + (100000 + random.nextInt(900000));
        } while (studentRepo.existsByRegistrationNumber(regNo));

        return regNo;
    }
}
