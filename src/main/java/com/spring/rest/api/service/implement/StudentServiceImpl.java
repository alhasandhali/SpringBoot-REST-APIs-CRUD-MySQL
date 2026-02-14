package com.spring.rest.api.service.implement;

import com.spring.rest.api.entity.Student;
import com.spring.rest.api.repository.StudentRepository;
import com.spring.rest.api.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public Student findStudentById(String id) {
        return studentRepository.findById(id).orElse(null);
    }

    @Override
    public List<Student> findStudentByName(String name) {
        return List.of();
    }

    @Override
    public List<Student> findStudentByEmail(String email) {
        return List.of();
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Student updateStudent(String id, Student student) {
        Student updateStudent = studentRepository.findById(id).orElse(null);
        if (updateStudent != null) {
            updateStudent.setStudentName(student.getStudentName());
            updateStudent.setStudentEmail(student.getStudentEmail());
            updateStudent.setStudentPhone(student.getStudentPhone());
            updateStudent.setProgram(student.getProgram());
            updateStudent.setBatch(student.getBatch());
            updateStudent.setPassword(student.getPassword());
            updateStudent.setDob(student.getDob());
            return studentRepository.save(updateStudent);
        }
        return null;
    }

    @Override
    public void deleteStudentById(String id) {
        studentRepository.deleteById(id);
    }
}
