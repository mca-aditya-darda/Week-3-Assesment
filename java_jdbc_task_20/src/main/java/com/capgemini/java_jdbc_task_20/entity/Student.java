package com.capgemini.java_jdbc_task_20.entity;

public class Student {

    private int id;
    private String name;
    private String course;
    private int semester;

    public Student() {}

    public Student(String name, String course, int semester) {
        this.name = name;
        this.course = course;
        this.semester = semester;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public String getCourse() {
        return course;
    }

    public int getSemester() {
        return semester;
    }
}