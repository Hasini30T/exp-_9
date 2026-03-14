package com.klu.studentapi.controller;

import org.springframework.web.bind.annotation.*;

import com.klu.studentapi.exception.InvalidInputException;
import com.klu.studentapi.exception.StudentNotFoundException;

@RestController
@RequestMapping("/student")
public class StudentController {

    @GetMapping("/{id}")
    public String getStudent(@PathVariable int id) {

        if(id <= 0){
            throw new InvalidInputException("Invalid student ID");
        }

        if(id != 1){
            throw new StudentNotFoundException("Student not found with ID " + id);
        }

        return "Student ID: 1, Name: Hasini, Course: CSE";
    }
}