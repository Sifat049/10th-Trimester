package com.class2.demo.service;

import org.springframework.stereotype.Component;

@Component
public class UniversityService {// bean is an object that spring manages

    public String getName(){
        return "United International University";
    }

}
