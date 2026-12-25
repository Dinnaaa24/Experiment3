package com.example;

public class Student {

    private long id;
    private String name;
    private String major;

    public Student(long id, String name, String major) {
        this.id = id;
        this.name = name;
        this.major = major;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getMajor() {
        return major;
    }
}