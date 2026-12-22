package com.schwab.courseregistration.repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.schwab.courseregistration.model.Enrollment;
import com.schwab.courseregistration.model.EnrollmentStatus;

@Repository
public class InMemoryEnrollmentRepository {

    // LinkedHashMap keeps the insertion order used by the waitlist.
    private final Map<String, Enrollment> enrollments = new LinkedHashMap<>();

    public boolean exists(String courseId, String studentId) {
        return enrollments.containsKey(key(courseId, studentId));
    }

    public void save(Enrollment enrollment) {
        enrollments.put(key(enrollment.getCourseId(), enrollment.getStudentId()), enrollment);
    }

    public Enrollment find(String courseId, String studentId) {
        return enrollments.get(key(courseId, studentId));
    }

    public void delete(String courseId, String studentId) {
        enrollments.remove(key(courseId, studentId));
    }

    public long countEnrolled(String courseId) {
        return enrollments.values().stream()
                .filter(e -> e.getCourseId().equals(courseId))
                .filter(e -> e.getStatus() == EnrollmentStatus.ENROLLED)
                .count();
    }

    public List<Enrollment> findEnrolled(String courseId) {
        return enrollments.values().stream()
                .filter(e -> e.getCourseId().equals(courseId))
                .filter(e -> e.getStatus() == EnrollmentStatus.ENROLLED)
                .toList();
    }

    public List<Enrollment> findWaitlisted(String courseId) {
        return enrollments.values().stream()
                .filter(e -> e.getCourseId().equals(courseId))
                .filter(e -> e.getStatus() == EnrollmentStatus.WAITLISTED)
                .toList();
    }

    public List<Enrollment> findAll(String courseId) {
        return new ArrayList<>(enrollments.values().stream()
                .filter(e -> e.getCourseId().equals(courseId))
                .toList());
    }

    private String key(String courseId, String studentId) {
        return courseId + "::" + studentId;
    }
}
