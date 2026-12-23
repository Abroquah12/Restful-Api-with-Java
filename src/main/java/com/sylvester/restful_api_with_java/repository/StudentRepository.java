package com.sylvester.restful_api_with_java.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import  com.sylvester.restful_api_with_java.models.Student;

public interface StudentRepository extends JpaRepository<Student, Integer>{

}