package com.schwab.courseregistration.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.schwab.courseregistration.dto.EnrollmentResponse;
import com.schwab.courseregistration.model.EnrollmentStatus;
import com.schwab.courseregistration.repository.InMemoryCourseRepository;
import com.schwab.courseregistration.repository.InMemoryEnrollmentRepository;

class EnrollmentServiceTest {

    private EnrollmentService enrollmentService;

    @BeforeEach
    void setUp() {
        enrollmentService = new EnrollmentService(
                new InMemoryCourseRepository(),
                new InMemoryEnrollmentRepository());
    }

    @Test
    void enrollsStudentWhenCapacityIsAvailable() {
        EnrollmentResponse response =
                enrollmentService.enroll("JAVA-101", "S1", true);

        assertEquals(EnrollmentStatus.ENROLLED, response.getStatus());
    }

    @Test
    void addsStudentToWaitlistWhenCourseIsFull() {
        enrollmentService.enroll("JAVA-101", "S1", true);
        enrollmentService.enroll("JAVA-101", "S2", true);

        EnrollmentResponse response =
                enrollmentService.enroll("JAVA-101", "S3", true);

        assertEquals(EnrollmentStatus.WAITLISTED, response.getStatus());
    }

    @Test
    void rejectsDuplicateEnrollmentOrWaitlistRequest() {
        enrollmentService.enroll("JAVA-101", "S1", true);

        assertThrows(IllegalArgumentException.class,
                () -> enrollmentService.enroll("JAVA-101", "S1", true));
    }

    @Test
    void promotesEarliestWaitlistedStudentAfterDrop() {
        enrollmentService.enroll("JAVA-101", "S1", true);
        enrollmentService.enroll("JAVA-101", "S2", true);
        enrollmentService.enroll("JAVA-101", "S3", true);
        enrollmentService.enroll("JAVA-101", "S4", true);

        enrollmentService.drop("JAVA-101", "S1");

        assertEquals(EnrollmentStatus.ENROLLED,
                enrollmentService.getEnrolledStudents("JAVA-101").stream()
                        .filter(e -> e.getStudentId().equals("S3"))
                        .findFirst().orElseThrow().getStatus());

        assertEquals("S4",
                enrollmentService.getWaitlistedStudents("JAVA-101").get(0).getStudentId());
    }

    @Test
    void rejectsStudentWhoHasNotCompletedPrerequisite() {
        assertThrows(IllegalArgumentException.class,
                () -> enrollmentService.enroll("JAVA-101", "S1", false));
    }

    @Test
    void rejectsDropWhenStudentIsNotEnrolled() {
        assertThrows(IllegalArgumentException.class,
                () -> enrollmentService.drop("JAVA-101", "S1"));
    }

    @Test
    void rejectsRepeatedDrop() {
        enrollmentService.enroll("JAVA-101", "S1", true);
        enrollmentService.drop("JAVA-101", "S1");

        assertThrows(IllegalArgumentException.class,
                () -> enrollmentService.drop("JAVA-101", "S1"));
    }

    @Test
    void rejectsUnknownCourse() {
        assertThrows(IllegalArgumentException.class,
                () -> enrollmentService.enroll("UNKNOWN", "S1", true));
    }
}
