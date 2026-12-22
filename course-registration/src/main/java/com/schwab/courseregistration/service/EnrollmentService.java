package com.schwab.courseregistration.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.schwab.courseregistration.dto.EnrollmentResponse;
import com.schwab.courseregistration.model.CourseOffering;
import com.schwab.courseregistration.model.Enrollment;
import com.schwab.courseregistration.model.EnrollmentStatus;
import com.schwab.courseregistration.repository.InMemoryCourseRepository;
import com.schwab.courseregistration.repository.InMemoryEnrollmentRepository;

@Service
public class EnrollmentService {

    private final InMemoryCourseRepository courseRepository;
    private final InMemoryEnrollmentRepository enrollmentRepository;

    public EnrollmentService(InMemoryCourseRepository courseRepository,
                             InMemoryEnrollmentRepository enrollmentRepository) {
        this.courseRepository = courseRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    public synchronized EnrollmentResponse enroll(String courseId, String studentId,
                                                   boolean prerequisiteCompleted) {
        validateStudentId(studentId);
        CourseOffering course = getCourse(courseId);

        if (enrollmentRepository.exists(courseId, studentId)) {
            throw new IllegalArgumentException("Student already has an enrollment or waitlist entry");
        }

        if (!prerequisiteCompleted) {
            throw new IllegalArgumentException("Student has not completed the required prerequisite");
        }

        EnrollmentStatus status;
        if (enrollmentRepository.countEnrolled(courseId) < course.getCapacity()) {
            status = EnrollmentStatus.ENROLLED;
        } else {
            status = EnrollmentStatus.WAITLISTED;
        }

        Enrollment enrollment = new Enrollment(courseId, studentId, status);
        enrollmentRepository.save(enrollment);

        String message = status == EnrollmentStatus.ENROLLED
                ? "Enrollment successful"
                : "Course is full. Student added to waitlist";

        return new EnrollmentResponse(message, courseId, studentId, status);
    }

    public synchronized EnrollmentResponse drop(String courseId, String studentId) {
        validateStudentId(studentId);
        getCourse(courseId);

        Enrollment existing = enrollmentRepository.find(courseId, studentId);
        if (existing == null || existing.getStatus() != EnrollmentStatus.ENROLLED) {
            throw new IllegalArgumentException("No active enrollment found for this student");
        }

        enrollmentRepository.delete(courseId, studentId);
        promoteNextEligibleStudent(courseId);

        return new EnrollmentResponse("Enrollment dropped", courseId, studentId, null);
    }

    public synchronized List<Enrollment> getEnrolledStudents(String courseId) {
        getCourse(courseId);
        return enrollmentRepository.findEnrolled(courseId);
    }

    public synchronized List<Enrollment> getWaitlistedStudents(String courseId) {
        getCourse(courseId);
        return enrollmentRepository.findWaitlisted(courseId);
    }

    private void promoteNextEligibleStudent(String courseId) {
        // Eligibility is captured when the learner requests enrollment.
        // Ineligible learners are not placed on the waitlist, so every queued
        // learner is eligible. This method promotes the earliest waitlisted learner.
        List<Enrollment> waitlisted = enrollmentRepository.findWaitlisted(courseId);
        if (!waitlisted.isEmpty()) {
            Enrollment next = waitlisted.get(0);
            next.setStatus(EnrollmentStatus.ENROLLED);
        }
    }

    private CourseOffering getCourse(String courseId) {
        if (courseId == null || courseId.isBlank()) {
            throw new IllegalArgumentException("Course ID is required");
        }

        CourseOffering course = courseRepository.findById(courseId);
        if (course == null) {
            throw new IllegalArgumentException("Course not found: " + courseId);
        }
        return course;
    }

    private void validateStudentId(String studentId) {
        if (studentId == null || studentId.isBlank()) {
            throw new IllegalArgumentException("Student ID is required");
        }
    }
}
