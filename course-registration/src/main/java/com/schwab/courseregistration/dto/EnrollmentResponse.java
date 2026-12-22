package com.schwab.courseregistration.dto;

import com.schwab.courseregistration.model.EnrollmentStatus;

public class EnrollmentResponse {

    private final String message;
    private final String courseId;
    private final String studentId;
    private final EnrollmentStatus status;

    public EnrollmentResponse(String message, String courseId, String studentId,
                              EnrollmentStatus status) {
        this.message = message;
        this.courseId = courseId;
        this.studentId = studentId;
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public String getCourseId() {
        return courseId;
    }

    public String getStudentId() {
        return studentId;
    }

    public EnrollmentStatus getStatus() {
        return status;
    }
}
