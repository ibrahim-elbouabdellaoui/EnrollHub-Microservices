package com.ibrahim.enrollment.enrollment_service.dtos;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class StudentDto {

    private Long id;

    private String cnie;

    private String firstName;

    private String lastName;

    private String email;
}
