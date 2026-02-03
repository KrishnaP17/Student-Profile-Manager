package com.example.assignment4;

import java.io.Serializable;

public class Student implements Serializable {

    //Assignment 4.
    //File Name: Student.
    //Krishna Patel.

    String name, email, department;
    int avatarId, id;

    public Student(String name, String email, String department, int avatarId, int id) {
        this.name = name;
        this.email = email;
        this.department = department;
        this.avatarId = avatarId;
        this.id = id;
    }

    public Student(){

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getAvatarId() {
        return avatarId;
    }

    public void setAvatarId(int avatarId) {
        this.avatarId = avatarId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
