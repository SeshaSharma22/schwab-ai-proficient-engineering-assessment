package com.schwab.courseregistration.controller;

import java.util.List;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.schwab.courseregistration.dto.EnrollmentRequest;
import com.schwab.courseregistration.dto.EnrollmentResponse;
import com.schwab.courseregistration.model.Enrollment;
import com.schwab.courseregistration.service.EnrollmentService;

@RestController
@RequestMapping("/courses/{courseId}")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @PostMapping("/enroll")
    public EnrollmentResponse enroll(@PathVariable String courseId,
                                     @Valid @RequestBody EnrollmentRequest request) {
        try {
            return enrollmentService.enroll(courseId, request.getStudentId(),
                    request.isPrerequisiteCompleted());
        } catch (IllegalArgumentException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, ex.getMessage());
        }
    }

    @DeleteMapping("/drop/{studentId}")
    public EnrollmentResponse drop(@PathVariable String courseId,
                                   @PathVariable String studentId) {
        try {
            return enrollmentService.drop(courseId, studentId);
        } catch (IllegalArgumentException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, ex.getMessage());
        }
    }

    @GetMapping("/enrollments")
    public List<Enrollment> getEnrolledStudents(@PathVariable String courseId) {
        try {
            return enrollmentService.getEnrolledStudents(courseId);
        } catch (IllegalArgumentException ex) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, ex.getMessage());
        }
    }

    @GetMapping("/waitlist")
    public List<Enrollment> getWaitlistedStudents(@PathVariable String courseId) {
        try {
            return enrollmentService.getWaitlistedStudents(courseId);
        } catch (IllegalArgumentException ex) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, ex.getMessage());
        }
    }
}
