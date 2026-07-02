package com.saikat.curdSpringBootMongoDbAtlas.repo;

import com.saikat.curdSpringBootMongoDbAtlas.model.Student;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface StudentRepo extends MongoRepository<Student, String> {

    boolean existsByRegistrationNumber(String regNo);

    boolean existsByEmail(String email);

    Optional<Student> findByRegistrationNumber(String registrationNumber);

    Optional<Student> findByEmail(String email);
}
