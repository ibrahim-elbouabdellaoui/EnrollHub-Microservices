package com.ibrahim.enrollment.enrollment_service.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.ibrahim.enrollment.enrollment_service.dtos.StudentDto;

@FeignClient(name = "student-service")
public interface StudentClient {

    @GetMapping("/students/{id}")
    StudentDto getStudentById(@PathVariable Long id);

    @GetMapping("/students/cnie/{cnie}")
    StudentDto getStudentByCnie(@PathVariable("cnie") String cnie);


}
