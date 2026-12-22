package com.schwab.courseregistration.dto;

import jakarta.validation.constraints.NotBlank;

public class EnrollmentRequest {

    @NotBlank
    private String studentId;

    @NotBlank
    private String studentName;

    private boolean prerequisiteCompleted;

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public boolean isPrerequisiteCompleted() {
        return prerequisiteCompleted;
    }

    public void setPrerequisiteCompleted(boolean prerequisiteCompleted) {
        this.prerequisiteCompleted = prerequisiteCompleted;
    }
}
