# Design Specification — Course Registration and Waitlist

## 1. Scope

This implementation covers one course offering and the following operations:

- Enroll an eligible student.
- Add an eligible student to the waitlist when capacity is full.
- Drop an active enrollment.
- Promote the earliest waitlisted student after a seat becomes available.
- View enrolled and waitlisted students.

It is intentionally a small service and does not implement a complete registration platform.

## 2. Service boundary and components

- `EnrollmentController`: exposes the REST endpoints and maps service validation failures to HTTP responses.
- `EnrollmentService`: owns the enrollment rules, capacity check, drop operation, and waitlist promotion.
- `InMemoryCourseRepository`: holds the configured course offering.
- `InMemoryEnrollmentRepository`: stores enrollment records and returns enrolled and waitlisted records in insertion order.
- `CourseOffering`, `Enrollment`, and `EnrollmentStatus`: represent the course and enrollment state.
- `EnrollmentRequest` and `EnrollmentResponse`: represent the API input and output.

The controller does not implement business rules. The service is the single place where those rules are applied.

## 3. Data and API design

The prototype uses in-memory Java collections. One course is configured at startup:

- `courseId`: `JAVA-101`
- `courseName`: `Java Fundamentals`
- `capacity`: `2`

An enrollment record contains a course ID, student ID, and status (`ENROLLED` or `WAITLISTED`).

Endpoints:

| Method | Path | Purpose |
|---|---|---|
| POST | `/courses/{courseId}/enroll` | Enroll or waitlist a student |
| DELETE | `/courses/{courseId}/drop/{studentId}` | Drop an active enrollment |
| GET | `/courses/{courseId}/enrollments` | List enrolled students |
| GET | `/courses/{courseId}/waitlist` | List waitlisted students |

The enrollment request contains `studentId`, `studentName`, and `prerequisiteCompleted`.

## 4. Assumptions and eligibility policy

1. The caller supplies whether the prerequisite has been completed. This is a prototype assumption; a real system would verify this against trusted academic records.
2. A student who has not completed the prerequisite is rejected and is not added to the waitlist.
3. Therefore, every student in the waitlist has already passed the prerequisite check. The promotion process can select the first waitlisted record without rechecking eligibility.
4. A student may have at most one record for a course, including a waitlist record.
5. The waitlist is FIFO: the first eligible student added is the first student promoted.
6. A drop is valid only for a currently enrolled student. A repeated drop or an attempt to drop a waitlisted student is rejected.

## 5. Invariants

- Enrolled count must never exceed the course capacity.
- A student must not have two records for the same course.
- A student is either enrolled or waitlisted, never both.
- Only prerequisite-eligible students may be enrolled or waitlisted.
- After a successful drop, if the waitlist is non-empty, its earliest student is promoted.
- Invalid operations must not change enrollment state.

## 6. Concurrency and persistence

The service methods are synchronized. This provides a simple in-process critical section for the capacity check, record creation, drop, and promotion operations.

The approach is appropriate only for this single-instance in-memory prototype. It does not coordinate multiple application instances and does not provide durable storage. A production system should use a database transaction, a unique constraint on `(course_id, student_id)`, and database-level locking or another concurrency strategy to protect capacity and promotion updates.

## 7. Trade-offs and limitations

- Only one course is configured in the repository.
- Data is cleared when the application restarts.
- Prerequisite status is supplied by the request rather than verified by an external system.
- There is no authentication or authorization.
- The API uses simple error responses and can be extended with a consistent error-response model.
- There is no endpoint to create courses or update capacity because these are outside the bounded feature.

## 8. Verification

The service tests cover available capacity, full capacity, duplicate requests, FIFO promotion, prerequisite failure, invalid drops, repeated drops, and unknown courses. A controller test checks request validation for a missing student ID.

Run the test suite with:

```bash
mvn clean test
```

Record the actual test result after running it locally. Do not claim tests passed until the command completes successfully in the target environment.
