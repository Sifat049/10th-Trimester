package com.class2.demo.controllers;

import com.class2.demo.models.Student;
import com.class2.demo.service.UniversityService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.class2.demo.service.StudentService;

@Controller // This is a bean a java object that spring instantiates, configures and manages
public class StudentController {

    private final StudentService studentService;
    private final UniversityService universityService;
    // Dependency Injection
    public StudentController(StudentService studentService, UniversityService universityService){
        this.studentService = studentService;
        this.universityService=universityService;
    }

    @GetMapping("/")//Read data from browser request
    public String home(){

        return "index";//templates/index.html

    }


    @PostMapping("/submit")//creates data for browser request
    public String submitStudent(
            @RequestParam String name,//Reads the parameter "name"
            @RequestParam int id,
            @RequestParam double cgpa,
            Model model){//model takes the params and create output object for request


        Student student = new Student(name,id,cgpa);
        String grade = studentService.calculateGrade(cgpa);
        String uni = universityService.getName();
        model.addAttribute("student",student);
        model.addAttribute("grade",grade);
        model.addAttribute("university",uni);


        return "result";//templates/result.html

    }


}

