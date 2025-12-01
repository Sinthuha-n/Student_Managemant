package com.sinthu.first.service;

import com.sinthu.first.dto.StudentDto;
import com.sinthu.first.entity.Student;
import com.sinthu.first.exception.ResourceNotFoundException;
import com.sinthu.first.mapper.StudentMapper;
import com.sinthu.first.repository.StudentRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class StudentServiceImpl implements StudentService {

    private StudentRepository studentRepository;

    @Override
    public StudentDto createStudent(StudentDto studentDto) {

        Student student = StudentMapper.mapToStudent(studentDto);
        Student createStudent = studentRepository.save(student);
        return StudentMapper.mapTostudentDto(createStudent);
    }

    @Override
    public StudentDto getStudentById(Long studentId) {
        Student student = studentRepository.findById(studentId).orElseThrow(() -> new ResourceNotFoundException("Student is not exists with given Id: "+ studentId));
        return StudentMapper.mapTostudentDto(student);
    }

    @Override
    public List<StudentDto> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        return students.stream().map(student -> StudentMapper.mapTostudentDto(student)).collect(Collectors.toList());
    }

    @Override
    public StudentDto updateStudent(Long studentId, StudentDto updateStudent) {
        Student student = studentRepository.findById(studentId).orElseThrow(() -> new ResourceNotFoundException("Student in not exists with given Id:"+ studentId));
        student.setFirstName(updateStudent.getFirstName());
        student.setLastNmae(updateStudent.getLastName());
        student.setEmail(updateStudent.getEmail());

        Student updatedStudent = studentRepository.save(student);
        return StudentMapper.mapTostudentDto(updatedStudent);
    }

    @Override
    public void deleteStudent(Long studentId) {
        Student student = studentRepository.findById(studentId).orElseThrow(() -> new ResourceNotFoundException("Student in not exists with given Id:"+ studentId));

        studentRepository.deleteById(studentId);
    }
}
