package com.momessagng.springsecurity.controller;

import com.momessagng.springsecurity.Course;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Arrays;
import java.util.List;
@RestController
@RequestMapping("/api/v2")
public class demoController2 {
    @GetMapping("/courses")
    List<Course> RetrieveAllCourses(){
    return Arrays.asList(
      new Course("5", "SpringBoot5", "Ranga5"),
      new Course("6", "SpringBoot6", "Ranga6")
    );
}

}
