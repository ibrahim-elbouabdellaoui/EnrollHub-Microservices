package com.ibrahim.enrollment.student_service.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ibrahim.enrollment.student_service.dtos.StudentRequestDto;
import com.ibrahim.enrollment.student_service.dtos.StudentResponseDto;
import com.ibrahim.enrollment.student_service.entities.Student;
import com.ibrahim.enrollment.student_service.repositories.StudentRepository;

@Service
public class StudentServiceImp implements StudentService {

    private final StudentRepository studentRepository ;

    public StudentServiceImp(StudentRepository studentRepository){
        this.studentRepository = studentRepository ;
    }



    @Override
    public StudentResponseDto createStudent(StudentRequestDto studentRequestDto){

        Student newStudent = new Student() ;

        newStudent.setCnie(studentRequestDto.getCnie());
        newStudent.setEmail(studentRequestDto.getEmail());
        newStudent.setFirstName(studentRequestDto.getFirstName());
        newStudent.setLastName(studentRequestDto.getLastName());

        Student saveStudent = studentRepository.save(newStudent) ;

        return mapToResponseDto(saveStudent) ;

    }


    @Override
    public List<StudentResponseDto> getAllStudents() {

        return studentRepository.findAll()
                .stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }


    @Override
    public StudentResponseDto getStudentById(Long id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Student not found with id: " + id));

        return mapToResponseDto(student);
    }


    @Override
    public StudentResponseDto getStudentByCnie(String cnie) {

        Student student = studentRepository.findByCnie(cnie)
                .orElseThrow(() ->
                        new RuntimeException("Student not found with cnie: " + cnie));

        return mapToResponseDto(student);
    }



    @Override
    public StudentResponseDto updateStudent(Long id,
                                            StudentRequestDto dto) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Student not found with id: " + id));

        
        student.setCnie(dto.getCnie());
        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setEmail(dto.getEmail());

        Student updatedStudent = studentRepository.save(student);

        return mapToResponseDto(updatedStudent);
    }



    @Override
    public void deleteStudent(Long id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Student not found with id: " + id));

        studentRepository.delete(student);
    }







    private StudentResponseDto mapToResponseDto(Student student){


        StudentResponseDto studentResponseDto = new StudentResponseDto() ;

        studentResponseDto.setId(student.getId());
        studentResponseDto.setCnie(student.getCnie()) ;
        studentResponseDto.setEmail(student.getEmail()) ;
        studentResponseDto.setFirstName(student.getFirstName()) ;
        studentResponseDto.setLastName(student.getLastName()) ;

        return studentResponseDto ;

    }


    
}
