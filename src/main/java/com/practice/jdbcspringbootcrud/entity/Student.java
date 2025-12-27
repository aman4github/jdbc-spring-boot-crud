package com.practice.jdbcspringbootcrud.entity;

public class Student {
    private String name;
    private int roll;
    private String city;
    private int marks;

    public Student() {
    }

    public Student(String name, int roll, String city, int marks) {
        this.name = name;
        this.roll = roll;
        this.city = city;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRoll() {
        return roll;
    }


    public void setRoll(int roll) {
        this.roll = roll;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", roll=" + roll +
                ", city='" + city + '\'' +
                ", marks=" + marks +
                '}';
    }
}

