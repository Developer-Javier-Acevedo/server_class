package com.javier.class_tracker.students;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @PostMapping
    public Student create(@RequestBody Student student) {
        return service.create(student);
    }

    @GetMapping
    public List<Student> list() {
        return service.findAll();
    }

    @GetMapping("/by-country")
    public Map<String, Long> byCountry() {
        return service.studentsByCountry();
    }
}