package com.ibrahim.enrollment.enrollment_service.dtos;


import lombok.*;

@Getter
@Setter
@Builder
public class EnrollmentRequestDto {

    private String cnie;

    private Long courseId;
    
}
