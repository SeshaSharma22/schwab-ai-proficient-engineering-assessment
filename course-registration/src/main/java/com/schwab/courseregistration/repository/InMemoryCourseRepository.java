package com.schwab.courseregistration.repository;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Repository;

import com.schwab.courseregistration.model.CourseOffering;

@Repository
public class InMemoryCourseRepository {

    private final Map<String, CourseOffering> courses = new ConcurrentHashMap<>();

    public InMemoryCourseRepository() {
        courses.put("JAVA-101", new CourseOffering("JAVA-101", "Java Fundamentals", 2));
    }

    public CourseOffering findById(String courseId) {
        return courses.get(courseId);
    }
}
