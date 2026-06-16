package com.ibrahim.enrollment.enrollment_service.dtos;


import lombok.*;

@Getter
@Setter
@Builder
public class EnrollmentResponseDto {

    private Long enrollmentId;

    private String studentCnie;

    private String courseName;

    private String date;

    private String description ;

    private int credits ;

    private boolean deletable;
    
}
