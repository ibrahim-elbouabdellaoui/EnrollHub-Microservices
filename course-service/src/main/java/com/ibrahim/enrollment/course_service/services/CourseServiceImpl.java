package com.ibrahim.enrollment.course_service.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ibrahim.enrollment.course_service.clients.EnrollmentClient;
import com.ibrahim.enrollment.course_service.dtos.CourseRequestDto;
import com.ibrahim.enrollment.course_service.dtos.CourseResponseDto;
import com.ibrahim.enrollment.course_service.entities.Course;
import com.ibrahim.enrollment.course_service.repositories.CourseRepository;



@Service
public class CourseServiceImpl implements CourseService {


    private final CourseRepository courseRepository ;

    private final EnrollmentClient enrollmentClient;

    

    public CourseServiceImpl(CourseRepository courseRepository,EnrollmentClient enrollmentClient){
        this.courseRepository = courseRepository ;
        this.enrollmentClient = enrollmentClient;
    }

    @Override
    public CourseResponseDto createCourse(CourseRequestDto dto) {

        Course course = Course.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .credits(dto.getCredits())
                .build();

        return mapToDto(courseRepository.save(course));
    }

    @Override
    public CourseResponseDto getCourseById(Long id) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Course not found with id: " + id));

        return mapToDto(course);
    }

    @Override
    public List<CourseResponseDto> getAllCourses() {

        return courseRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public CourseResponseDto updateCourse(Long id, CourseRequestDto dto) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Course not found with id: " + id));

        course.setTitle(dto.getTitle());
        course.setDescription(dto.getDescription());
        course.setCredits(dto.getCredits());

        return mapToDto(courseRepository.save(course));
    }

    @Override
    public void deleteCourse(Long id) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Course not found with id: " + id));

        courseRepository.delete(course);
    }



    private CourseResponseDto mapToDto(Course course) {

        return CourseResponseDto.builder()
                .id(course.getId())
                .title(course.getTitle())
                .description(course.getDescription())
                .credits(course.getCredits())
                .enrolledCount(enrollmentClient.getEnrolledCount(course.getId()))
                .build();
    }
    
    
}
