package com.ibrahim.enrollment.student_service.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentResponseDto {
    
    private Long id;

    private String cnie ;

    private String firstName;

    private String lastName;

    private String email;
}
