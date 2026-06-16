package com.ibrahim.enrollment.student_service.services;

import java.util.List;

import com.ibrahim.enrollment.student_service.dtos.StudentRequestDto;
import com.ibrahim.enrollment.student_service.dtos.StudentResponseDto;

public interface StudentService  {

    StudentResponseDto createStudent(StudentRequestDto studentRequestDto) ;

    List<StudentResponseDto> getAllStudents() ;

    StudentResponseDto getStudentById(Long id) ;

    StudentResponseDto updateStudent(Long id,StudentRequestDto studentRequestDto) ;

    void deleteStudent(Long id) ;

    StudentResponseDto getStudentByCnie(String cnie) ;

}
