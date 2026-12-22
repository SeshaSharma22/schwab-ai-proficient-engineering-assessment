package com.schwab.courseregistration.model;

public class Enrollment {

    private final String courseId;
    private final String studentId;
    private EnrollmentStatus status;

    public Enrollment(String courseId, String studentId, EnrollmentStatus status) {
        this.courseId = courseId;
        this.studentId = studentId;
        this.status = status;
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

    public void setStatus(EnrollmentStatus status) {
        this.status = status;
    }
}
