package com.sylvester.restful_api_with_java.controllers;


import jakarta.persistence.*;

import static jakarta.persistence.GenerationType.SEQUENCE;

@Entity
@Table(name = "Students")
public class Student {


    @Id
    @GeneratedValue(strategy = SEQUENCE)
    private Integer Id;

    @Column
    private String Name;

    @Column
    private int age;

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
