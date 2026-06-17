package com.ibrahim.enrollment.course_service.entities ;

import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.annotation.Id;

import lombok.*;

@Document(indexName = "courses")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourseDocument {

    @Id
    private Long id;

    private String title;

    private String description;
}