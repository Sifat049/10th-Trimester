package com.class2.demo.service;

import com.class2.demo.models.Student;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

@Service// This is a bean a java object that spring instantiates , configures and manages
public class StudentService {
    public Student createStudent(
            String name,
            int id,
            double cgpa){
        Student student = new Student(
                name,
                id,
                cgpa
        );
        return student;
    }

    public String calculateGrade(double cgpa){
        if(cgpa >= 3.5)
            return "Excellent";
        else if(cgpa >= 3.0)
            return "Good";
        else
            return "Need Improvement";
    }
}
