package com.ibrahim.enrollment.student_service.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ibrahim.enrollment.student_service.dtos.StudentRequestDto;
import com.ibrahim.enrollment.student_service.dtos.StudentResponseDto;
import com.ibrahim.enrollment.student_service.services.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService ;

    public StudentController(StudentService studentService){
        this.studentService = studentService ;
    }



    @PostMapping
    public ResponseEntity<StudentResponseDto> createStudent(
        @RequestBody StudentRequestDto studentRequestDto
    ){

        StudentResponseDto createdStudent = studentService.createStudent(studentRequestDto) ;

        return new ResponseEntity<>(createdStudent,HttpStatus.CREATED) ;

    }



    @GetMapping
    public ResponseEntity<List<StudentResponseDto>> getAllStudent(){

        List<StudentResponseDto> students = studentService.getAllStudents() ;

        return ResponseEntity.ok(students) ;
    }


    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDto> getStudentById(
        @PathVariable Long id
    ){

        StudentResponseDto studentResponseDto = studentService.getStudentById(id) ;

        return ResponseEntity.ok(studentResponseDto) ;
    }


    @GetMapping("/cnie/{cnie}")
    public ResponseEntity<StudentResponseDto> getStudentByCnie(
            @PathVariable String cnie) {

        return ResponseEntity.ok(
                studentService.getStudentByCnie(cnie));
    }



    @PutMapping("/{id}")
    public ResponseEntity<StudentResponseDto> updateStudent(
        @PathVariable Long id,
        @RequestBody StudentRequestDto studentRequestDto
    ){

        StudentResponseDto updatedStudent = studentService.updateStudent(id, studentRequestDto) ;

        return ResponseEntity.ok(updatedStudent); 
    }



    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(
        @PathVariable Long id
    ){

        studentService.deleteStudent(id);

        return ResponseEntity.noContent().build() ;

    }

    
}
