package com.example.dangthongoc1.controller;
import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.dangthongoc1.model.Student;



@RequestMapping("/api")
@RestController
public class StudentController {

    @GetMapping("/hello")
    public String getHello() {
        return "Hello Spring Boot Api";
    }

    @GetMapping("/greet")
    public String greet(@RequestParam String name) {
        return "Xin chao " + name;
    }

    @GetMapping("/student/search")
    public String search(
        @RequestParam String keyword,
        @RequestParam(defaultValue = "1") int page) {
        return "keyword = " + keyword + " || page = " + page;
    }

    @GetMapping("/student/{id}")
    public String getStudentWithId(@PathVariable int id) {
        return "Sinh vien co ma : " + id;
    }
    
    
    @GetMapping("/student")
    public Student getStudent(){
        return new Student(1,"Nguyen Van A",20) ;
    }
    @GetMapping("/students")
    public List<Student> getAllStudent() {
        List<Student> student = new ArrayList<>() ;
        student.add(new Student(2,"Nguyen Van B",25));
        student.add(new Student(3,"Nguyen Van C",30));
        return student ;
    }
    
}
