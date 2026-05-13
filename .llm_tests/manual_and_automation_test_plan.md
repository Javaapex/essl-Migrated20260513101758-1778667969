**Test Plan for Migrated Java Project**

**Unit Test Inventory**

1. `ProjectApplication`:
	* `main` method: assert `SpringApplication.run` is called with correct arguments
2. `AttendanceController`:
	* `buildSummary` method: assert correct string formatting
	* `sendAttendanceEmailHtml` method: assert correct email sending
3. `AttendanceCronPM`:
	* `sendDailyEmail` method: assert correct email sending and logging

**Automated Test Plan**

1. Integration tests:
	* Test SOAP client and parser functionality
	* Test email sending functionality
2. API checks:
	* Test attendance API endpoints (e.g. GET /api/attendance, POST /api/attendance)
3. Regression suite:
	* Test attendance report generation
	* Test weekly attendance report generation
	* Test daily attendance email sending

**Manual Test Cases**

1. Top user flows:
	* User logs in and views attendance report
	* User submits attendance data and views report
	* User views weekly attendance report
	* User views daily attendance email
2. Test steps:
	* Log in as user
	* Navigate to attendance report page
	* Submit attendance data
	* View report
	* Verify report data
3. Expected results:
	* Attendance report is displayed correctly
	* Attendance data is submitted and reported correctly
	* Weekly attendance report is displayed correctly
	* Daily attendance email is sent correctly

**Version-Migration Focus**

1. Tests likely to break due to dependency/runtime version changes:
	* SOAP client and parser functionality (due to changes in SOAP protocol or library versions)
	* Email sending functionality (due to changes in email library or SMTP server configurations)
	* Attendance report generation (due to changes in database schema or report generation library)
	* Weekly attendance report generation (due to changes in report generation library or database schema)
	* Daily attendance email sending (due to changes in email library or SMTP server configurations)