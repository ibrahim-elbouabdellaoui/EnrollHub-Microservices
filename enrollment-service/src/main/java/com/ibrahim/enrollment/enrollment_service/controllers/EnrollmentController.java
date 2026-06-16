package com.ibrahim.enrollment.enrollment_service.controllers;


import com.ibrahim.enrollment.enrollment_service.dtos.EnrollmentRequestDto;
import com.ibrahim.enrollment.enrollment_service.dtos.EnrollmentResponseDto;
import com.ibrahim.enrollment.enrollment_service.services.EnrollmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/enrollments")
@RequiredArgsConstructor
public class EnrollmentController {

    private final EnrollmentService enrollmentService;



    @PostMapping
    public ResponseEntity<EnrollmentResponseDto> enroll(
            @RequestBody EnrollmentRequestDto dto) {

        return new ResponseEntity<>(
                enrollmentService.enroll(dto),
                HttpStatus.CREATED
        );
    }

    @GetMapping("/student/{cnie}")
    public ResponseEntity<List<EnrollmentResponseDto>>
    getDashboard(@PathVariable String cnie) {

        return ResponseEntity.ok(
                enrollmentService.getStudentDashboard(cnie)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelEnrollment(
            @PathVariable Long id) {

        enrollmentService.cancelEnrollment(id);

        return ResponseEntity.noContent().build();
    }


    @GetMapping("/course/{id}")
    public ResponseEntity<Long> getEnrolledCount(
        @PathVariable Long id
    ){

        return ResponseEntity.ok(
            enrollmentService.getEnrolledCount(id)
        );


    }
}
