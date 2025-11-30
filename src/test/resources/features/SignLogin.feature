Feature: User Authentication (Signup, Login, Logout)

	Background:
		Given user is on the home page

  # TC 01
	Scenario: TC_UA_001 Verify New User Registration
		When user clicks on Signup Login button
		And user enters valid signup name and unique email
		And user fills account details and clicks create account
		Then account created message should be visible

  # TC 02
	Scenario: TC_UA_002 Verify Valid Login
		When user clicks on Signup Login button
		And user enters valid login credentials
		Then user should be logged in as "Mohamed Hamada"

  # TC 03
	Scenario: TC_UA_003 Verify Invalid Login Credentials
		When user clicks on Signup Login button
		And user enters email "wrong@test.com" and password "wrongpass"
		Then login error message should be visible

  # TC 04
	Scenario: TC_UA_004 Verify Logout
		Given user is logged in
		When user clicks logout
		Then user should be navigated to login page

  # TC 05
	Scenario: TC_UA_005 Verify Signup with Existing Email
		When user clicks on Signup Login button
		And user enters signup name "Test" and email "mu7ammad23013126@gmail.com"
		Then signup error message "Email Address already exist!" should be visible

  # TC 06
	Scenario: TC_UA_006 Verify Login with Empty Fields
		When user clicks on Signup Login button
		And user enters email "" and password ""
		Then login email validation message should appear

  # TC 07
	Scenario: TC_UA_007 Verify Signup Invalid Email Format
		When user clicks on Signup Login button
		And user enters signup name "Name" and email "josef@test"
		Then signup email validation message should appear

  # TC 08
	Scenario: TC_UA_008 Verify Session Persistence
		Given user is logged in
		When user refreshes the page
		Then user should remain logged in

  # TC 09
	Scenario: TC_UA_009 Verify Login Empty Email
		When user clicks on Signup Login button
		And user enters email "" and password "123456"
		Then login email validation message should appear

  # TC 10
	Scenario: TC_UA_010 Verify Login Empty Password
		When user clicks on Signup Login button
		And user enters email "test@test.com" and password ""
		Then login password validation message should appear

  # TC 11
	Scenario: TC_UA_011 Verify Signup Uppercase Email
		When user clicks on Signup Login button
    # Using dynamic step in code to generate unique upper email
		And user enters valid signup name and unique email
		And user fills account details and clicks create account
		Then account created message should be visible

  # TC 12
	Scenario: TC_UA_012 Verify Login Uppercase Email
		When user clicks on Signup Login button
    # System allows uppercase login (Positive), or fails (Negative). Assuming it allows:
		And user enters email "MU7AMMAD23013126@GMAIL.COM" and password "Entaomry@1125"
		Then user should be logged in as "Mohamed Hamada"

  # TC 13
	Scenario: TC_UA_013 Verify Signup Empty Email
		When user clicks on Signup Login button
		And user enters signup name "Name" and email ""
		Then signup email validation message should appear

  # TC 14
	Scenario: TC_UA_014 Verify Signup Empty Name
		When user clicks on Signup Login button
		And user enters signup name "" and email "valid@test.com"
		Then signup name validation message should appear

  # TC 15
	Scenario: TC_UA_015 Verify Password Masking
		When user clicks on Signup Login button
		Then password field should be masked

  # TC 16 (Skipped)
	Scenario: TC_UA_016 Verify Show/Hide Password
		Then test is skipped due to missing feature or api

  # TC 17 (Skipped)
	Scenario: TC_UA_017 Verify Password Strength
		Then test is skipped due to missing feature or api

  # TC 18
	Scenario: TC_UA_018 Verify Duplicate Email Case Sensitive
		When user clicks on Signup Login button
		And user enters signup name "Test" and email "MU7AMMAD23013126@GMAIL.COM"
		Then signup error message "Email Address already exist!" should be visible

  # TC 19 (Skipped)
	Scenario: TC_UA_019 Verify Session Timeout
		Then test is skipped due to missing feature or api

  # TC 20 (Skipped)
	Scenario: TC_UA_020 Verify Error Disappears on correction
		Then test is skipped due to missing feature or api

  # TC 21
	Scenario: TC_UA_021 Verify Login Email Trimming
		When user clicks on Signup Login button
		And user enters valid email with spaces
		Then user should be logged in as "Mohamed Hamada"

  # TC 22
	Scenario: TC_UA_022 Verify Logout Button Visibility
		Given user is on the login page
    # Ensuring we are logged out
		Then logout button should not be visible

  # TC 23
	Scenario: TC_UA_023 Verify Back Button after Logout
		Given user is logged in
		When user clicks logout
		And user navigates back
		Then user should not be logged in
