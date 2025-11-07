package com.springBoot.RestApi.LearningRestApi.service.Impl;

import com.springBoot.RestApi.LearningRestApi.DTO.AddStudentRequestDTO;
import com.springBoot.RestApi.LearningRestApi.DTO.StudentDTO;
import com.springBoot.RestApi.LearningRestApi.entity.Students;
import com.springBoot.RestApi.LearningRestApi.respository.StudentRepository;
import com.springBoot.RestApi.LearningRestApi.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<StudentDTO> getAllStudents() {
        List<Students> students = studentRepository.findAll();
        return students.stream()
                .map(student -> modelMapper.map(student,StudentDTO
                        .class))
                .toList();

    }
    @Override
   public StudentDTO getStudentById(Long id)
    {
        Students student =  studentRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Student not found with id :"+id));
        return modelMapper.map(student,StudentDTO.class);
    }
    @Override
    public StudentDTO createNewStudent(AddStudentRequestDTO addStudentRequestDTO)
    {
        Students newStudent = modelMapper.map(addStudentRequestDTO,Students.class);
        Students students = studentRepository.save(newStudent);

        return modelMapper.map(students,StudentDTO.class);
    }

    @Override
    public void deleteStudentById(long id)
    {
        if (!studentRepository.existsById(id)){
            throw new IllegalArgumentException("Student Does not exist : "+id);
        }
        studentRepository.deleteById(id);
    }
    @Override
    public StudentDTO updateStudent(long id,AddStudentRequestDTO addStudentRequestDTO)
    {
        Students student =  studentRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Student not found with id :"+id));
        modelMapper.map(addStudentRequestDTO,student);
        student = studentRepository.save(student);
        return modelMapper.map(student,StudentDTO.class);
    }

    @Override
    public StudentDTO updatePartialStudent(long id, Map<String, Object> updates) {
        Students student =  studentRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Student not found with id :"+id));
        updates.forEach((field,value)->{
            switch (field)
            {
                case "name" : student.setName((String)value);
                break;
                case "email" : student.setEmail((String) value);
                break;
                default: throw  new IllegalArgumentException("Field not possible to set");
            }
        });
        Students savedStudent = studentRepository.save(student);
        return modelMapper.map(savedStudent,StudentDTO.class);
    }
}



