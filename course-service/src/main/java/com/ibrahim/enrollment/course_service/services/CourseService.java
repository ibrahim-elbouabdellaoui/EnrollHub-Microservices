package com.ibrahim.enrollment.course_service.services;

import java.util.List;

import com.ibrahim.enrollment.course_service.dtos.CourseRequestDto;
import com.ibrahim.enrollment.course_service.dtos.CourseResponseDto;



public interface CourseService {

    CourseResponseDto createCourse(CourseRequestDto dto);

    CourseResponseDto getCourseById(Long id);

    List<CourseResponseDto> getAllCourses();

    CourseResponseDto updateCourse(Long id, CourseRequestDto dto);

    void deleteCourse(Long id);

}
