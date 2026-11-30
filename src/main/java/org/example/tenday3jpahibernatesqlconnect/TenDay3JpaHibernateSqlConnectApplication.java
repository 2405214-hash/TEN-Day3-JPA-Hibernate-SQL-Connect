package org.example.tenday3jpahibernatesqlconnect;

import org.example.tenday3jpahibernatesqlconnect.entity.Student;
import org.example.tenday3jpahibernatesqlconnect.repository.StudentRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class TenDay3JpaHibernateSqlConnectApplication {

    public static void main(String[] args) {
        SpringApplication.run(
                TenDay3JpaHibernateSqlConnectApplication.class, args);
    }

    @Bean
    CommandLineRunner run(StudentRepository repository) {
        return args -> {

            // Insert sample students
            repository.saveAll(List.of(
                    new Student("Rahul", "rahul@gmail.com", 21),
                    new Student("Priya", "priya@gmail.com", 22),
                    new Student("Aman", "aman@gmail.com", 19),
                    new Student("Neha", "neha@gmail.com", 24)
            ));

            // Fetch all students
            System.out.println("\n--- All Students ---");
            repository.findAll().forEach(System.out::println);

            // Custom JPQL query: Search by name
            System.out.println("\n--- Students named Rahul ---");
            repository.findStudentsByName("Rahul")
                    .forEach(student ->
                            System.out.println(student.getName()));

            // Custom JPQL query: Search by age
            System.out.println("\n--- Students older than 20 ---");
            repository.findStudentsOlderThan(20)
                    .forEach(student ->
                            System.out.println(student.getName()));
        };
    }
}