package com.ibrahim.enrollment.course_service.config;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.ibrahim.enrollment.course_service.repositories.CourseRepository;
import com.ibrahim.enrollment.course_service.repositories.CourseSearchRepository;
import com.ibrahim.enrollment.course_service.entities.CourseDocument;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class CourseIndexer implements CommandLineRunner {

    private final CourseRepository courseRepository;
    private final CourseSearchRepository searchRepository;

    @Override
    public void run(String... args) {

        searchRepository.deleteAll();

        List<CourseDocument> docs =
                courseRepository.findAll()
                        .stream()
                        .map(course -> CourseDocument.builder()
                                .id(course.getId())
                                .title(course.getTitle())
                                .description(course.getDescription())
                                .build())
                        .toList();

        searchRepository.saveAll(docs);

        System.out.println("Courses indexed !");
    }
}