# Backend Test Cases

Command used: `mvn test` in `FlexiConnectBE/`

Summary from test run:
- Total test classes: 6
- Total tests run: 51
- Passed: 51
- Failures: 0
- Errors: 0
- Skipped: 0

| Test class | Test name | What it checks | Main inputs | Expected result | Run result |
| :--- | :--- | :--- | :--- | :--- | :--- |
| `ApplicationServiceTest` | `applyToJob_CandidateNotFound_ThrowsBadRequest` | Rejects job application when candidate profile is missing | User with no candidate record | Throws `ResponseStatusException` (400) | PASS |
| `ApplicationServiceTest` | `applyToJob_JobPostNotFound_ThrowsNotFound` | Rejects application when job post ID does not exist | Valid candidate, missing job ID | Throws `ResponseStatusException` (404) | PASS |
| `ApplicationServiceTest` | `applyToJob_AlreadyApplied_ThrowsConflict` | Blocks duplicate application for the same job | Candidate and job already applied | Throws `ResponseStatusException` (409) | PASS |
| `ApplicationServiceTest` | `reviewApplication_EmployerNotFound_ThrowsNotFound` | Rejects review when employer profile is missing | User with no employer record | Throws `ResponseStatusException` (404) | PASS |
| `ApplicationServiceTest` | `reviewApplication_ApplicationNotFound_ThrowsNotFound` | Rejects review when application ID does not exist | Valid employer, missing application ID | Throws `ResponseStatusException` (404) | PASS |
| `ApplicationServiceTest` | `reviewApplication_UnauthorizedEmployer_ThrowsForbidden` | Blocks employer from reviewing another company's application | Different employer user | Throws `ResponseStatusException` (403) | PASS |
| `ApplicationServiceTest` | `reviewApplication_AcceptApplication_Success` | Accepts application and sends email notification | Owner employer, `ACCEPTED` status | Status updated, email sent | PASS |
| `ApplicationServiceTest` | `reviewApplication_RejectApplication_Success` | Rejects application and sends email notification | Owner employer, `REJECTED` status | Status updated, email sent | PASS |
| `ApplicationServiceTest` | `withdrawApplication_CandidateNotFound_ThrowsBadRequest` | Rejects withdrawal when candidate profile is missing | User with no candidate record | Throws `ResponseStatusException` (400) | PASS |
| `ApplicationServiceTest` | `withdrawApplication_ApplicationNotFound_ThrowsNotFound` | Rejects withdrawal when application ID is missing | Valid candidate, missing application ID | Throws `ResponseStatusException` (404) | PASS |
| `ApplicationServiceTest` | `withdrawApplication_DifferentCandidate_ThrowsForbidden` | Blocks candidate from withdrawing another user's application | Another candidate user | Throws `ResponseStatusException` (403) | PASS |
| `ApplicationServiceTest` | `withdrawApplication_AlreadyRejected_ThrowsBadRequest` | Blocks withdrawal if application is already rejected | Application with `REJECTED` status | Throws `ResponseStatusException` (400) | PASS |
| `ApplicationServiceTest` | `withdrawApplication_Success` | Withdraws pending application and updates status | Owner candidate, `PENDING` application | Status set to `WITHDRAWN` | PASS |
| `EducationHistoryServiceTest` | `delete_OtherCandidateRecord_ThrowsAccessDeniedAndKeepsRecord` | Blocks candidate from deleting another user's education item | User A, education ID of User B | Throws `AccessDeniedException`, not deleted | PASS |
| `EducationHistoryServiceTest` | `delete_OwnRecord_Success` | Allows candidate to delete their own education item | User A, education ID of User A | Calls `deleteById` once | PASS |
| `InterviewServiceTest` | `createSession_ApplicationNotFound_ThrowsRuntimeException` | Fails mock interview start when application is missing | Missing application ID | Throws `RuntimeException` | PASS |
| `InterviewServiceTest` | `createSession_UnauthorizedCandidate_ThrowsRuntimeException` | Blocks mock interview start for another candidate's application | Different candidate user | Throws `RuntimeException` | PASS |
| `InterviewServiceTest` | `createSession_Success` | Creates interview session and generates first AI question | Valid candidate, valid application | Returns saved `InterviewSession` | PASS |
| `InterviewServiceTest` | `completeSession_SessionNotFound_ThrowsRuntimeException` | Fails completion when interview session is missing | Missing session ID | Throws `RuntimeException` | PASS |
| `InterviewServiceTest` | `completeSession_UnauthorizedCandidate_ThrowsRuntimeException` | Blocks completing another candidate's interview session | Different candidate user | Throws `RuntimeException` | PASS |
| `InterviewServiceTest` | `completeSession_Success` | Calculates average score and marks session completed | Owner candidate, session turns | Session saved as `COMPLETED` | PASS |
| `InterviewServiceTest` | `getSessionTurns_UnauthorizedCandidate_ThrowsRuntimeException` | Blocks reading interview turns of another candidate | Different candidate user | Throws `RuntimeException` | PASS |
| `InterviewServiceTest` | `getSessionTurns_Success` | Returns ordered list of turns for interview session | Owner candidate, valid session | Returns list of `InterviewTurn` | PASS |
| `JobPostServiceTest` | `createJobPost_EmployerNotFound_ThrowsRuntimeException` | Fails job creation when employer profile is missing | User with no employer record | Throws `RuntimeException` | PASS |
| `JobPostServiceTest` | `createJobPost_InvalidStatus_ThrowsRuntimeException` | Rejects job post creation with invalid status value | Employer, invalid status string | Throws `RuntimeException` | PASS |
| `JobPostServiceTest` | `createJobPost_Success` | Creates and saves new job post for employer | Valid employer, `JobPostRequest` | Returns saved `JobPostResponse` | PASS |
| `JobPostServiceTest` | `updateJobPost_JobNotFound_ThrowsRuntimeException` | Fails job update when job post ID is missing | Valid employer, missing job ID | Throws `RuntimeException` | PASS |
| `JobPostServiceTest` | `updateJobPost_AccessDenied_ThrowsRuntimeException` | Blocks employer from editing another company's job post | Different employer user | Throws `RuntimeException` | PASS |
| `JobPostServiceTest` | `updateJobPost_Success` | Updates job post fields and saves changes | Owner employer, valid update request | Returns updated `JobPostResponse` | PASS |
| `JobPostServiceTest` | `deleteJobPost_AccessDenied_ThrowsRuntimeException` | Blocks employer from deleting another company's job post | Different employer user | Throws `RuntimeException` | PASS |
| `JobPostServiceTest` | `deleteJobPost_Success` | Deletes job post owned by the employer | Owner employer, valid job ID | Calls `delete` once | PASS |
| `JobPostServiceTest` | `viewJobPost_IncrementsViewCount` | Increments job view count by 1 on view | Job post with `viewCount = 5` | `viewCount` becomes `6` | PASS |
| `PaymentTransactionServiceTest` | `createPremiumPayment_Success` | Saves pending transaction and returns MoMo pay URL | User, package, amount 500000 | Saves `PENDING` tx, returns `payUrl` | PASS |
| `PaymentTransactionServiceTest` | `updateTransactionStatus_NotFound_ThrowsRuntimeException` | Fails status update when order ID does not exist | Order ID `"UNKNOWN"` | Throws `RuntimeException` | PASS |
| `PaymentTransactionServiceTest` | `updateTransactionStatus_Success` | Updates transaction status and MoMo transaction ID | Order `"ORDER_123"`, status `SUCCESS` | Status and `momoTransId` saved | PASS |
| `PaymentTransactionServiceTest` | `handleMomoCallback_TransactionNotFound_ThrowsRuntimeException` | Fails callback when transaction code is not found | Valid signature, unknown order ID | Throws `RuntimeException` | PASS |
| `PaymentTransactionServiceTest` | `handleMomoCallback_SuccessResult_CreatesUserPackage` | Activates user package on valid MoMo success callback | Valid signature, `resultCode = 0`, matching amount | Status `SUCCESS`, creates `UserPackage` | PASS |
| `PaymentTransactionServiceTest` | `handleMomoCallback_FailedResult_MarksTransactionFailed` | Marks transaction failed without creating package | Valid signature, `resultCode = 1006` | Status `FAILED`, no `UserPackage` saved | PASS |
| `PaymentTransactionServiceTest` | `handleMomoCallback_DowngradeNotAllowed_ThrowsIllegalStateException` | Blocks buying lower or equal price package while active | Active higher-price package | Throws `IllegalStateException` | PASS |
| `PaymentTransactionServiceTest` | `handleMomoCallback_InvalidSignature_RejectedWithoutChangingState` | Rejects callback when HMAC signature is invalid | Invalid signature | Returns `false`, status stays `PENDING` | PASS |
| `PaymentTransactionServiceTest` | `handleMomoCallback_CalledTwice_CreatesOnlyOneUserPackage` | Prevents duplicate package creation on repeat callback | Same valid callback sent twice | Both return `true`, saves 1 `UserPackage` | PASS |
| `PaymentTransactionServiceTest` | `handleMomoCallback_AmountMismatchOrMalformed_Rejected` | Rejects callback with wrong or non-numeric amount | Amount `"1000"` or `"not-a-number"` | Returns `false`, no `UserPackage` saved | PASS |
| `UserServiceTest` | `registerCandidate_Success` | Registers new candidate with encoded password | New email, valid DTO | Saves `User` and `Candidate` | PASS |
| `UserServiceTest` | `registerCandidate_EmailAlreadyExists_ThrowsIllegalArgumentException` | Blocks registration when email is already taken | Existing email | Throws `IllegalArgumentException` | PASS |
| `UserServiceTest` | `registerCandidate_RoleNotFound_ThrowsIllegalArgumentException` | Fails registration if `CANDIDATE` role is missing | Valid DTO, missing role in DB | Throws `IllegalArgumentException` | PASS |
| `UserServiceTest` | `login_Success` | Authenticates active user and returns JWT token | Valid email and password | Returns `UserLoginResponse` with token | PASS |
| `UserServiceTest` | `login_WrongPassword_ThrowsBadCredentialsException` | Rejects login when password does not match | Valid email, wrong password | Throws `BadCredentialsException` | PASS |
| `UserServiceTest` | `login_BannedUser_ThrowsDisabledException` | Blocks login for banned user accounts | User with `BANNED` status | Throws `DisabledException` | PASS |
| `UserServiceTest` | `login_DeletedUser_ThrowsDisabledException` | Blocks login for deleted user accounts | User with `DELETED` status | Throws `DisabledException` | PASS |
| `UserServiceTest` | `getUserByEmail_NotFound_ThrowsUsernameNotFoundException` | Fails lookup when email does not exist | `"unknown@gmail.com"` | Throws `UsernameNotFoundException` | PASS |
| `UserServiceTest` | `getCurrentUser_InvalidToken_ThrowsBadCredentialsException` | Rejects invalid JWT token when fetching current user | `"invalid_token"` | Throws `BadCredentialsException` | PASS |
