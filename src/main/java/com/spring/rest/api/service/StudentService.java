package com.spring.rest.api.service;

import com.spring.rest.api.entity.Student;

import java.util.List;

public interface StudentService {
//    Create
    Student saveStudent(Student student);
//    Read
    Student findStudentById(String id);
    List<Student> findStudentByName(String name);
    List<Student> findStudentByEmail(String email);
    List<Student> getAllStudents();
//    Update
    Student updateStudent(String id, Student student);
//    Delete
    void deleteStudentById(String id);
}
