# Course Registration and Waitlist Management

A small Spring Boot REST service for one course offering. It supports enrollment, dropping an enrollment, and FIFO waitlist promotion.

## Requirements

- Java 17
- Maven 3.6+ (or use the Maven wrapper if you add one)
- Eclipse IDE with Maven integration

## Import into Eclipse

1. Extract the project ZIP.
2. In Eclipse, select **File → Import → Maven → Existing Maven Projects**.
3. Select the extracted `course-registration` folder.
4. Finish the import and wait for Maven dependencies to download.
5. Run `CourseRegistrationApplication` as a Java Application.

The application starts on `http://localhost:8080`.

## Run tests

From a terminal in the project folder:

```bash
mvn clean test
```

In Eclipse, right-click `src/test/java` and select **Run As → JUnit Test**.

## Demo course

The in-memory repository creates one course when the application starts:

- Course ID: `JAVA-101`
- Course name: `Java Fundamentals`
- Capacity: `2`

Application data is stored in memory and is reset whenever the application restarts.

## API examples

### Enroll a student

```http
POST http://localhost:8080/courses/JAVA-101/enroll
Content-Type: application/json
```

```json
{
  "studentId": "S101",
  "studentName": "Asha",
  "prerequisiteCompleted": true
}
```

The `studentName` is accepted as request information for readability; the current prototype stores the student ID and enrollment status only.

### Drop an enrollment

```http
DELETE http://localhost:8080/courses/JAVA-101/drop/S101
```

### List enrolled students

```http
GET http://localhost:8080/courses/JAVA-101/enrollments
```

### List waitlisted students

```http
GET http://localhost:8080/courses/JAVA-101/waitlist
```

You can use Postman, curl, or another REST client to call these endpoints.

## Business rules and assumptions

1. Only the preconfigured `JAVA-101` offering is available.
2. A student must indicate that the prerequisite is completed before enrollment. A student who fails this check is rejected and is not added to the waitlist.
3. A student can have only one record per course, whether enrolled or waitlisted.
4. When capacity is available, an eligible student is enrolled. Otherwise, the student is added to the waitlist.
5. When an enrolled student drops, the earliest waitlisted student is promoted.
6. Since prerequisite eligibility is checked before a waitlist entry is created, every student in the waitlist is eligible. This makes the promotion policy consistent for this prototype.
7. Dropping a student who is not currently enrolled returns an error. A waitlisted student cannot use the drop-enrollment endpoint in this version.

## Concurrency and limitations

The service methods that change enrollment state are synchronized. This serializes operations inside this single application instance and prevents two requests handled by that instance from exceeding course capacity.

This is not a distributed locking or database transaction solution. The in-memory data is lost on restart, and synchronization does not coordinate multiple application instances. A production implementation should use database transactions, a unique constraint for `(course_id, student_id)`, and an appropriate row-level lock or other concurrency control around capacity checks and promotion.

## Project scope

This project intentionally does not include a frontend, authentication, payments, course catalog, multi-term registration, deployment, or a persistent database. These are outside the assessment's stated scope.
