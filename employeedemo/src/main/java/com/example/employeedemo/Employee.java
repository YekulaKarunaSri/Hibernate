package com.example.employeedemo;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Employee {

    @Id
    private int id;
    private String name;
    private String email;
    private String dept;
    private int joind;

    public Employee() {
    	
    }

    public Employee(int id, String name, String email,String dept,int joind) {
        this.id= id;
        this.name= name;
        this.email=email;
        this.dept=dept;
        this.joind=joind;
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

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDept() {
        return dept;
    }

    public void setCourse(String dept) {
        this.dept = dept;
    }
    public int getJoind() {
        return joind;
    }

    public void setJoind(int joind) {
        this.joind = joind;
    }
}