package com.example.springboot_mongo_db;

import com.example.springboot_mongo_db.dto.Address;
import com.example.springboot_mongo_db.dto.Gender;
import com.example.springboot_mongo_db.dto.Student;
import com.example.springboot_mongo_db.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.util.List;

@SpringBootApplication
public class SpringbootMongoDbApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringbootMongoDbApplication.class, args);
    }

    @Bean
    CommandLineRunner runner(StudentRepository repository, MongoTemplate mongoTemplate) {
        return args -> {
            //Address address = new Address("India", "12345", "Delhi");
            Address address1 = new Address("India", "12345", "Delhi");
            List<String> subjects = List.of("computerscience", "Physics");
            Student student = new Student(
                    "priya",
                    "sharma1",
                    "oGw3m@example5.com",
                    Gender.FEMALE,
                    address1,
                    subjects,
                    BigDecimal.valueOf(1000),
                    LocalDateTime.now()
            );

            String email = "oGw3m@example5.com";

           // usingMongoTemplateAndQuery(repository,mongoTemplate,email,student);

            repository.findStudentByEmail(email).ifPresentOrElse(
                    existingStudent -> System.out.println(existingStudent + "already exists"),
                    () -> repository.insert(student)
            );
        };


    }

    private void usingMongoTemplateAndQuery(StudentRepository repository, MongoTemplate mongoTemplate, String email, Student student) {
        //custom query
        Query query = new Query();
        query.addCriteria(Criteria.where("email").is(email));

        List<Student> students = mongoTemplate.find(query, Student.class);

        if (students.size() > 1) {
            throw new IllegalArgumentException("found many students with email " + email);
        }
        if (students.isEmpty()) {
            repository.insert(student);
        } else {
            System.out.println(student + "already exists");
        }
    }
}
