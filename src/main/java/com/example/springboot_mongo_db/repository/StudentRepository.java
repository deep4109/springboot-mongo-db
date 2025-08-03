package com.example.springboot_mongo_db.repository;

import com.example.springboot_mongo_db.dto.Student;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface StudentRepository extends MongoRepository<Student,String> {

    Optional<Student> findStudentByEmail(String email);
}
