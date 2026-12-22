# AI Usage Record

## 1. Purpose of AI assistance

AI was used as an engineering assistant to help structure a small Spring Boot implementation, identify edge cases, and prepare an initial test and documentation checklist. The candidate is responsible for reviewing, running, modifying, and understanding the submitted implementation.

## 2. Prompts used and resulting decisions

The following is a concise record of the prompts used in this ChatGPT work session. Add any further prompts used while reviewing or changing the project before submission.

| Prompt / activity | AI suggestion or output | Candidate decision | Verification required / evidence |
|---|---|---|---|
| Review the supplied assessment and explain the expected implementation and deliverables. | Build a bounded course enrollment, drop, and FIFO waitlist feature; provide code, tests, design notes, AI-use record, and run instructions. | Accepted. Scope kept to one course offering. | Compare project scope and deliverables against the assessment PDF. |
| Propose a simple implementation for a Java 17 / Spring Boot project in Eclipse. | Use Spring Boot REST, in-memory repositories, a service layer, JUnit tests, and Maven. | Accepted as a minimal prototype; no frontend or external database added. | Import in Eclipse, start the app, and inspect generated Maven dependencies. |
| Generate an initial project with controller, service, repository, model, tests, and documentation. | Initial implementation uses synchronized service methods and insertion-ordered enrollment records for FIFO behavior. | Initial suggestion accepted as a starting point, subject to candidate review and corrections. | Run `mvn clean test`; manually exercise the REST endpoints; review concurrency and queue behavior. |
| Define the waitlist prerequisite policy. | Reject prerequisite-ineligible requests before they enter the waitlist; promote the earliest queued eligible learner. | Accepted. Ineligible learners are rejected and do not enter the queue. | Test prerequisite failure and verify the waitlist remains unchanged. |

## 3. AI-generated areas

AI assisted with the initial draft of:

- Project structure and Maven configuration.
- DTO, model, repository, service, and controller classes.
- Initial JUnit tests.
- README and design-specification drafts.
- This AI usage record.

## 4. Candidate review and verification checklist

Complete this section after testing locally. Do not mark an item complete unless it has actually been checked.

- [ ] Imported the project into Eclipse and resolved all Maven dependencies.
- [ ] Ran `mvn clean test` successfully.
- [ ] Reviewed each service method and can explain its behavior.
- [ ] Confirmed a full course places an eligible learner on the waitlist.
- [ ] Confirmed dropping an enrolled learner promotes the earliest waitlisted learner.
- [ ] Confirmed duplicate enrollment and repeated drop requests are rejected.
- [ ] Confirmed prerequisite failure does not create an enrollment or waitlist record.
- [ ] Manually called the REST endpoints and checked their responses.
- [ ] Reviewed the synchronized-method limitation for multiple application instances.
- [ ] Made any corrections needed and reran the tests.

## 5. Verification evidence to add

Before submission, add the actual date and outcome of the test run, for example:

- Environment: Java version, Maven version, operating system.
- Command executed: `mvn clean test`.
- Result: number of tests run, failures, errors, and skipped tests from the Maven output.
- Manual API checks: endpoints exercised and observed outcomes.
- Candidate changes: list the files changed after reviewing the AI-generated draft.

Do not state that a test passed unless it was executed and observed by the candidate.

## 6. Limitations

This is a single-instance in-memory prototype. It does not provide durable persistence, authentication, distributed locking, or authoritative prerequisite verification. These limitations are documented in the design specification.
