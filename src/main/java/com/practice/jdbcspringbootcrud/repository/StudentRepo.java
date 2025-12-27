package com.practice.jdbcspringbootcrud.repository;

import com.practice.jdbcspringbootcrud.entity.Student;
import com.practice.jdbcspringbootcrud.mapper.StudentRowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentRepo {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void insertData(Student student) {
        String SQL_QUERY = "INSERT INTO STUDENT (NAME, ROLL, CITY, MARKS) VALUES (?,?,?,?)";
        int status = jdbcTemplate.update(SQL_QUERY, student.getName(), student.getRoll(), student.getCity(), student.getMarks());
        System.out.println(status > 0 ? "Inserted" : "Not Inserted");
    }

    public void updateData(String name) {
        String SQL_QUERY = "UPDATE STUDENT SET MARKS = 10 WHERE NAME = ?";
        int status = jdbcTemplate.update(SQL_QUERY, name);
        System.out.println(status > 0 ? "Updated" : "Not Updated");
    }

    public void deleteData(String name) {
        String SQL_QUERY = "DELETE FROM STUDENT WHERE NAME = ?";
        int status = jdbcTemplate.update(SQL_QUERY, name);
        System.out.println(status > 0 ? "Deleted" : "Not Deleted");
    }

    public void fetchDataByName(String name) {
        String SQL_QUERY = "SELECT * FROM STUDENT WHERE NAME = ?";
        Student student = jdbcTemplate.queryForObject(SQL_QUERY, new StudentRowMapper(), name);
        System.out.println(student);
    }

    public void fetchAllData() {
        String SQL_QUERY = "SELECT * FROM STUDENT";
        List<Student> listStduent = jdbcTemplate.query(SQL_QUERY, new StudentRowMapper());

        for (Student student : listStduent) {
            System.out.println(student);
        }
    }
}

