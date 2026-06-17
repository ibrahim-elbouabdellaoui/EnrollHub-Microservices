package com.ibrahim.enrollment.course_service.services;

import java.util.List;

import com.ibrahim.enrollment.course_service.dtos.CourseRequestDto;
import com.ibrahim.enrollment.course_service.dtos.CourseResponseDto;
import com.ibrahim.enrollment.course_service.entities.CourseDocument;



public interface CourseService {

    CourseResponseDto createCourse(CourseRequestDto dto);

    CourseResponseDto getCourseById(Long id);

    List<CourseResponseDto> getAllCourses();

    CourseResponseDto updateCourse(Long id, CourseRequestDto dto);

    List<CourseResponseDto> search(String query) ;

    void deleteCourse(Long id);

}
