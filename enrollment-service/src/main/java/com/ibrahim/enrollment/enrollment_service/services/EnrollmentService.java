package com.ibrahim.enrollment.enrollment_service.services;


import com.ibrahim.enrollment.enrollment_service.dtos.EnrollmentRequestDto;
import com.ibrahim.enrollment.enrollment_service.dtos.EnrollmentResponseDto;

import java.util.List;


public interface EnrollmentService {

    EnrollmentResponseDto enroll(EnrollmentRequestDto dto);

    List<EnrollmentResponseDto> getStudentDashboard(String cnie);

    void cancelEnrollment(Long enrollmentId);

    Long getEnrolledCount(Long id) ;

}
