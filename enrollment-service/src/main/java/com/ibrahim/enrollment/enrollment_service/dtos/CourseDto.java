package com.ibrahim.enrollment.enrollment_service.dtos;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class CourseDto {

    private Long id;

    private String title;

    private String description;

    private int credits;
}
