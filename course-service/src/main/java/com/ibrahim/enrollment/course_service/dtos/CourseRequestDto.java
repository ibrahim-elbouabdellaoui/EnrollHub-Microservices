package com.ibrahim.enrollment.course_service.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CourseRequestDto {


    @NotBlank(message =  "Title is required")
    private String title ;

    private String description ;

    @Min(value = 1,message = "Credits must be greater than 0")
    private int credits ;
    
}
