package com.ibrahim.enrollment.course_service.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ENROLLMENT-SERVICE")
public interface EnrollmentClient {

    @GetMapping("/enrollments/course/{id}")
    Long getEnrolledCount(@PathVariable Long id);

}
