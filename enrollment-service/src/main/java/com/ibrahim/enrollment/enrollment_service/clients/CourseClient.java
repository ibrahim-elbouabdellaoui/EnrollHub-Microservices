package com.ibrahim.enrollment.enrollment_service.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.ibrahim.enrollment.enrollment_service.dtos.CourseDto;

@FeignClient(name = "course-service")
public interface CourseClient {

    @GetMapping("/courses/{id}")
    CourseDto getCourseById(
            @PathVariable Long id);
}
