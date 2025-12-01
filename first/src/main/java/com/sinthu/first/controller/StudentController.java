package com.sinthu.first.controller;

import com.sinthu.first.dto.StudentDto;
import com.sinthu.first.service.StudentService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@AllArgsConstructor
@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentService studentService;

    //build Add Student Rest API
    @PostMapping

    public ResponseEntity<StudentDto> createStudent(@RequestBody StudentDto studentDto){
        StudentDto savedStudent = studentService.createStudent(studentDto);
        return  new ResponseEntity<>(savedStudent, HttpStatus.CREATED);
    }


    //Build Get student Rest API
    @GetMapping("{id}")
    public ResponseEntity<StudentDto> getStudentById(@PathVariable("id") Long studentId){
        StudentDto studentDto = studentService.getStudentById(studentId);
        return new ResponseEntity<>(studentDto, HttpStatus.OK);

    }

    //Build Get All students
    public ResponseEntity<List<StudentDto>> getAllStudents(){
        List<StudentDto> students = studentService.getAllStudents();
        return new ResponseEntity<>(students, HttpStatus.OK);
    }
    //Build Update student
    @PutMapping("{id}")
    public ResponseEntity<StudentDto>updateStudent(@PathVariable("id") Long studentId, @RequestBody StudentDto updatedStudent){
       StudentDto studentDto = studentService.updateStudent(studentId, updatedStudent);
       return new ResponseEntity<>(studentDto, HttpStatus.OK);
    }

    //Build delete student Rest API
    @DeleteMapping("{id}")

    public ResponseEntity<String> deleteStudent(@PathVariable("id") long studentId){
        studentService.deleteStudent(studentId);
        return ResponseEntity.ok("Student Deleted Successfully!");
    }
}
