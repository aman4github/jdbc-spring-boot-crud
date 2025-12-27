package com.practice.jdbcspringbootcrud.config;

import com.practice.jdbcspringbootcrud.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

@Configuration
public class StudentConfig implements CommandLineRunner {
    @Autowired
    private StudentRepo studentRepo;

    @Override
    public void run(String... args) throws Exception {
//        studentRepo.insertData(new Student("Rohit", 22, "Kolkata", 555));
//        studentRepo.updateData("Rohit");
//        studentRepo.deleteData("Rohit");
//        studentRepo.fetchDataByName("Rohit");
        studentRepo.fetchAllData();
    }
}

