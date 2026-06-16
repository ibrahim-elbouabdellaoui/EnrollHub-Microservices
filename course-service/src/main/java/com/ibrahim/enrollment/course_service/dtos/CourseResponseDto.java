package com.ibrahim.enrollment.course_service.dtos;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;


@Builder
@Getter
@Setter
public class CourseResponseDto {

    private Long id ;

    private String title ;

    private String description ;

    private int credits ;

    private Long enrolledCount ;


    
}
