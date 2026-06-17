package com.ibrahim.enrollment.course_service.repositories ;


import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

import com.ibrahim.enrollment.course_service.entities.CourseDocument;

public interface CourseSearchRepository
        extends ElasticsearchRepository<CourseDocument, Long> {
}