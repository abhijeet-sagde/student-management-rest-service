package com.example.studentmanagement.service;

import com.example.studentmanagement.StudentRequest;

import java.util.List;

public interface StudentService {

    StudentRequest saveStudent(StudentRequest student);

    List<StudentRequest> getAllStudents();

    StudentRequest getStudentById(Integer id);

    void deleteStudent(Integer id);

    StudentRequest updateStudent(Integer id, StudentRequest student);
}