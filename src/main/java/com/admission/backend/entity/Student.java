package com.admission.backend.entity;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@Table(name="students")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String studentName;
    private String fatherName;
    private String motherName;
    private String dateOfBirth;
    private String gender;
    private String mobileNumber;
    private String email;
    private String address;
    private String courseApplyingFor;
    private String previousCollege;
    private String previousSchool;
    private String percentage;


}
