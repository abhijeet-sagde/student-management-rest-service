package com.example.studentmanagement.service;

import com.example.studentmanagement.StudentRequest;
import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.exception.StudentNotFoundException;
import com.example.studentmanagement.repository.StudentRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentServiceImpl implements StudentService {

    private static final Logger logger =
            LogManager.getLogger(StudentServiceImpl.class);

    private final StudentRepository repository;

    public StudentServiceImpl(StudentRepository repository) {
        this.repository = repository;
    }

    @Override
    public StudentRequest saveStudent(StudentRequest student) {

        logger.info("Saving student into database");

        Student entity = new Student(
                student.getId(),
                student.getName(),
                student.getCity()
        );

        Student savedEntity = repository.save(entity);
        student.setId(savedEntity.getId());
        student.setCity(savedEntity.getCity());
        student.setName(savedEntity.getName());

        return student;
    }

    @Override
    public List<StudentRequest> getAllStudents() {

        logger.info("Fetching all students");

        List<Student> students = repository.findAll();

        return students.stream()
                .map(student -> {
                    StudentRequest request =
                            new StudentRequest();

                    request.setId(student.getId());
                    request.setName(student.getName());
                    request.setCity(student.getCity());

                    return request;
                })
                .collect(Collectors.toList());
    }

    @Override
    public StudentRequest getStudentById(Integer id) {

        logger.info("Fetching student with id {}", id);

        Student student = repository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "Student not found with id " + id));

        StudentRequest request = new StudentRequest();

        request.setId(student.getId());
        request.setName(student.getName());
        request.setCity(student.getCity());

        return request;
    }

    @Override
    public void deleteStudent(Integer id) {

        logger.info("Deleting student with id {}", id);

        Student student = repository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "Student not found with id " + id));

        repository.delete(student);
    }

    @Override
    public StudentRequest updateStudent(
            Integer id,
            StudentRequest student) {

        logger.info("Updating student with id {}", id);

        Student existingStudent =
                repository.findById(id)
                        .orElseThrow(() ->
                                new StudentNotFoundException(
                                        "Student not found with id " + id + " to update the student"));

        existingStudent.setName(student.getName());
        existingStudent.setCity(student.getCity());

        existingStudent = repository.save(existingStudent);
        student.setId(existingStudent.getId());
        student.setName(existingStudent.getName());
        student.setCity(existingStudent.getCity());
        return student;
    }
}