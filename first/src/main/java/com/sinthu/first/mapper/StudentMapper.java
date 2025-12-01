package com.sinthu.first.mapper;
import com.sinthu.first.dto.StudentDto;
import com.sinthu.first.entity.Student;

public class StudentMapper {

   public static StudentDto mapTostudentDto(Student student){
       return new StudentDto(
               student.getId(),
               student.getFirstName(),
               student.getLastNmae(),
               student.getEmail()
       );
   }
   public static Student mapToStudent(StudentDto studentDto){
       return new Student(
               studentDto.getId(),
               studentDto.getFirstName(),
               studentDto.getLastName(),
               studentDto.getEmail()
       );
   }
}
