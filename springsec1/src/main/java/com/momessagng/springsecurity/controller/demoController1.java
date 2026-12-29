package com.momessagng.springsecurity.controller;

import com.momessagng.springsecurity.Course;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Arrays;
import java.util.List;
@RestController
@RequestMapping("/api/v1")
public class demoController1 {
    @GetMapping("/courses")
    List<Course> RetrieveAllCourses(){
    return Arrays.asList(
      new Course("1", "SpringBoot1", "Ranga1"),
      new Course("2", "SpringBoot2", "Ranga2"),
      new Course("3", "SpringBoot3", "Ranga3"),
      new Course("4", "SpringBoot4", "Ranga4")
    );
}


}
