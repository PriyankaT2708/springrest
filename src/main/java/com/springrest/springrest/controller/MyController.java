package com.springrest.springrest.controller;

import com.springrest.springrest.courseservice.CourseService;
import com.springrest.springrest.entities.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class MyController {
    @Autowired
    private CourseService courseService;
    @GetMapping("/home")
    public String home() {
        return "this is my home";
    }

    //get courses list
    @GetMapping("/courses")
    public List<Course> GetCourses()
    {

        return this.courseService.getCourses();
    }

}