package com.practice.jdbcspringbootcrud.mapper;

import com.practice.jdbcspringbootcrud.entity.Student;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentRowMapper implements RowMapper<Student> {

    @Override
    public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
        Student student = new Student();

        student.setName(rs.getString("NAME"));
        student.setRoll(rs.getInt("ROLL"));
        student.setCity(rs.getString("CITY"));
        student.setMarks(rs.getInt("MARKS"));

        return student;
    }
}

