# FlexiConnect User Guide

Live app: https://flexiconnectweb.onrender.com

## 1. Candidate Guide

### Step 1: Register and Log In
- **Goal:** Create a Candidate account and sign in.
- **Steps:**
  1. Open `/register` from the Login page.
  2. Enter your full name, email, password, and submit the form.
  3. Open `/login`, enter your email and password, and click **Log in**.
- **Screenshot:**
  ![Candidate Register](screenshots/user-guide/candidate-register.png)
  ![Login Page](screenshots/user-guide/login.png)
- **Common issues:**
  - Email already exists: use another email or log in directly.
  - Wrong password or banned account: check your credentials or contact an Admin.

### Step 2: Search Jobs and Apply
- **Goal:** Find an open job and submit an application.
- **Steps:**
  1. Open the home page (`/`) to browse open jobs.
  2. Filter by keyword, city, or job type, then click a job card to view details.
  3. Click **Apply**, attach your CV or cover letter, and submit.
  4. Visit `/applied` to track application status or withdraw a pending application.
- **Screenshot:**
  ![Public Job List](screenshots/user-guide/public-job-list.png)
  ![Candidate Applied Jobs](screenshots/user-guide/candidate-applied.png)
- **Common issues:**
  - Cannot apply twice: each candidate can apply once per job post.
  - Redirected to login: you must sign in as a Candidate before applying.

### Step 3: View and Update Profile
- **Goal:** Keep your personal info, education, work experience, and skills up to date.
- **Steps:**
  1. Open `/candidate-profile` from the header menu or dashboard.
  2. Edit your contact details and save.
  3. Add, edit, or delete your education, work experience, and skill items.
- **Screenshot:**
  ![Candidate Profile](screenshots/user-guide/candidate-profile.png)
- **Common issues:**
  - Missing required fields: fill in school name, degree, or job title before saving.

---

## 2. Employer Guide

### Step 1: Register an Employer Account
- **Goal:** Create a company account and wait for Admin verification.
- **Steps:**
  1. Click **Bạn là nhà tuyển dụng?** in the header to open `/employer-register`.
  2. Fill in company name, email, password, tax code, and location, then submit.
  3. Log in at `/login` after registration.
- **Screenshot:**
  ![Employer Register](screenshots/user-guide/employer-register.png)
- **Common issues:**
  - Company not verified yet: an Admin must approve your employer account before full access.

### Step 2: Post and Manage Jobs
- **Goal:** Create, edit, close, or delete job posts.
- **Steps:**
  1. Open `/employer-dashboard`.
  2. Fill in job title, salary range, location, job type, and description, then click **Submit**.
  3. Use the action buttons on each job card to edit, close, or delete the post.
- **Screenshot:**
  ![Employer Dashboard](screenshots/user-guide/employer-dashboard.png)
- **Common issues:**
  - Salary validation error: enter non-negative numbers for minimum and maximum salary.

### Step 3: Review Candidate Applications
- **Goal:** Inspect submitted CVs and accept or reject candidates.
- **Steps:**
  1. Open `/employer-applications-management`.
  2. Select a job post or browse incoming applications.
  3. Click **Accept** or **Reject** to update status and send an email notice.
- **Screenshot:**
  ![Employer Applications](screenshots/user-guide/employer-applications.png)
- **Common issues:**
  - Empty list: confirm you have at least one open job post with applications.

---

## 3. Admin Guide

### Step 1: Manage Users
- **Goal:** Search users, filter by role, and ban or activate accounts.
- **Steps:**
  1. Log in as an Admin and open `/admin-users-management`.
  2. Use the tabs (`All`, `Candidate`, `Employer`) and search bar to find a user.
  3. Update user status or delete an account if needed.
- **Screenshot:**
  ![Admin User Management](screenshots/user-guide/admin-users.png)
- **Common issues:**
  - Access denied: only accounts with the `ADMIN` role can open admin pages.

### Step 2: Approve Employers and Moderate Job Posts
- **Goal:** Verify pending employers and moderate job posts.
- **Steps:**
  1. Open `/admin-pending-employers` to approve or reject pending companies (with a reason).
  2. Open `/admin-jobposts-management` to view job posts and update their status (`OPEN`, `CLOSED`, `HIDDEN`).
- **Screenshot:**
  ![Admin Employer Approval](screenshots/user-guide/admin-employers.png)
- **Common issues:**
  - Reject button requires a reason: enter a rejection reason in the dialog before confirming.
