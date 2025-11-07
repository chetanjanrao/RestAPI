package com.springBoot.RestApi.LearningRestApi.controller;

import java.util.*;

import com.springBoot.RestApi.LearningRestApi.DTO.AddStudentRequestDTO;
import com.springBoot.RestApi.LearningRestApi.DTO.StudentDTO;


import com.springBoot.RestApi.LearningRestApi.service.StudentService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
public class StudentController {
    private final StudentService studentService;
    public  StudentController(StudentService studentService)
    {

        this.studentService = studentService;
    }
    @GetMapping("/students")
    public ResponseEntity<List<StudentDTO>> getStudent()
    {

      //  return ResponseEntity.status(HttpStatus.OK).body(studentService.getAllStudents());
       return ResponseEntity.ok(studentService.getAllStudents());
    }
    @GetMapping("students/{id}")
    public ResponseEntity<StudentDTO> getStudentById(@PathVariable Long id)
    {
        //    return studentService.getStudentById(id);
       return ResponseEntity.ok(studentService.getStudentById(id));
    }

    ///  Post api
    @PostMapping("/student")
    public ResponseEntity<StudentDTO> createNewStudent(@RequestBody AddStudentRequestDTO addStudentRequestDTO)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createNewStudent(addStudentRequestDTO));
    }
    // Delete Mapping
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable long id) // Use Void (uppercase V)
    {
        // 1. Execute the service logic (which likely returns void)
        studentService.deleteStudentById(id);

        // 2. Return the appropriate HTTP Response (204 No Content is best for DELETE)
        return ResponseEntity.noContent().build();
    }
    ///  Put mapping
    @PutMapping("/{id}")
    public ResponseEntity<StudentDTO> updateStudent(@PathVariable long id,@RequestBody AddStudentRequestDTO addStudentRequestDTO)
    {
        return ResponseEntity.ok(studentService.updateStudent(id,addStudentRequestDTO));
    }
    // Patch mapping
    @PatchMapping("/{id}")
    public ResponseEntity<StudentDTO> updatePartialStudent(@PathVariable long id,@RequestBody Map<String,Object> updates)
    {
        return ResponseEntity.ok(studentService.updatePartialStudent(id,updates));
    }
}
