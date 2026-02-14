package com.spring.rest.api.controller;

import com.spring.rest.api.entity.Student;
import com.spring.rest.api.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    private final StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return studentService.saveStudent(student);
    }

    @GetMapping
    public List<Student> findAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student findStudentById(@PathVariable String id) {
        return studentService.findStudentById(id);
    }

    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable String id, @RequestBody Student student) {
        return studentService.updateStudent(id, student);
    }

    @DeleteMapping("/{id}")
    public String deleteStudentById(@PathVariable String id) {
        studentService.deleteStudentById(id);
        return "Student delete successfully";
    }
}
