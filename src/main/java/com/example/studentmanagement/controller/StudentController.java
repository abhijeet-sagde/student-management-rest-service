package com.example.studentmanagement.controller;

import com.example.studentmanagement.StudentRequest;
import com.example.studentmanagement.service.StudentService;
import com.example.studentmanagement.service.StudentServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Valid;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/students")
public class StudentController {

    private static final Logger LOGGER =
            LogManager.getLogger(StudentServiceImpl.class);
    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @RequestMapping(method = RequestMethod.POST)
    public ResponseEntity<StudentRequest> saveStudent(
            @Valid @RequestBody StudentRequest student) throws Exception {

        ObjectMapper mapper = new ObjectMapper();

        LOGGER.info("Request Message : "
                        + mapper.writeValueAsString(student));

        StudentRequest s = service.saveStudent(student);

        LOGGER.info("Response Message Message : {}, status: {}"
                , mapper.writeValueAsString(student),HttpStatus.OK);

        return new ResponseEntity<>(s, HttpStatus.OK);
    }

    @GetMapping
    public List<StudentRequest> getAllStudents() {
        return service.getAllStudents();
    }

    @GetMapping("/{id}")
    public StudentRequest getStudentById(
            @PathVariable Integer id) {

        return service.getStudentById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(
            @PathVariable Integer id) {

        service.deleteStudent(id);

        return "Student Deleted Successfully";
    }

    @PutMapping("/{id}")
    public StudentRequest updateStudent(
            @PathVariable Integer id,
            @RequestBody StudentRequest student) {

        return service.updateStudent(id, student);
    }
}