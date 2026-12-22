package com.schwab.courseregistration.model;

public class CourseOffering {

    private final String courseId;
    private final String courseName;
    private final int capacity;

    public CourseOffering(String courseId, String courseName, int capacity) {
        if (courseId == null || courseId.isBlank()) {
            throw new IllegalArgumentException("Course ID is required");
        }
        if (courseName == null || courseName.isBlank()) {
            throw new IllegalArgumentException("Course name is required");
        }
        if (capacity <= 0) {
            throw new IllegalArgumentException("Course capacity must be greater than zero");
        }

        this.courseId = courseId;
        this.courseName = courseName;
        this.capacity = capacity;
    }

    public String getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getCapacity() {
        return capacity;
    }
}
