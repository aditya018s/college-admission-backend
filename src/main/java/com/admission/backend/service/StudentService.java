package com.admission.backend.service;

import com.admission.backend.entity.Student;
import com.admission.backend.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public Student saveStudent(Student student) {
        // Mobile validation
        if (!student.getMobileNumber().matches("\\d{10}")) {
            throw new RuntimeException("Mobile number must be 10 digits!");
        }

        // Email validation
        if (!student.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new RuntimeException("Invalid email format!");
        }

        return studentRepository.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }


}