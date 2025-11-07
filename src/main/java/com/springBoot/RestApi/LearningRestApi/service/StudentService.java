package com.springBoot.RestApi.LearningRestApi.service;

import com.springBoot.RestApi.LearningRestApi.DTO.AddStudentRequestDTO;
import com.springBoot.RestApi.LearningRestApi.DTO.StudentDTO;

import java.util.List;
import java.util.Map;

public interface StudentService {
    List<StudentDTO> getAllStudents();

    StudentDTO getStudentById(Long id);

     StudentDTO createNewStudent(AddStudentRequestDTO addStudentRequestDTO);

    void deleteStudentById(long id);



    StudentDTO updateStudent(long id, AddStudentRequestDTO addStudentRequestDTO);

    StudentDTO updatePartialStudent(long id, Map<String, Object> updates);
}
