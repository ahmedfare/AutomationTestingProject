Feature: Contact Us Form Submission and Validation
  Scenario: TC-CU-01: Verify successful form submission with valid data
    Given the user is on the Contact Us page
    When the user enters valid details using table:
      | Field   | Value         |
      | Name    | Ahmed Ali     |
      | Email   | test@mail.com |
      | Subject | Inquiry       |
      | Message | Hello         |
    And clicks the Submit button
    Then the form should be submitted successfully
    And a confirmation message "Success! Your details have been submitted successfully." should appear

  Scenario: TC-CU-02: Verify successful submission without file upload
    Given the user is on the Contact Us page
    When the user fills valid Name, Email, Subject, and Message
    And leaves the file upload field empty
    And clicks Submit
    Then the form should be submitted successfully
    And a confirmation message "Success!" should appear


  Scenario: TC-CU-03: Verify form validation when Name field is empty
    Given the user is on the Contact Us page
    When the user leaves the Name field empty
    And fills all other fields with valid data
    And clicks Submit
    Then the system should display a message "Name required"
    And the form should not be submitted

  Scenario: TC-CU-04: Verify form validation when Message field is empty
    Given the user is on the Contact Us page
    When the user fills all fields except Message
    And clicks Submit
    Then the system should show an error message "Message required"
    And prevent submission

  Scenario: TC-CU-05: Verify form validation when Subject field is empty
    Given the user is on the Contact Us page
    When the user leaves Subject empty
    And fills other fields with valid data
    And clicks Submit
    Then the system should show an error "Subject required"
    And block submission

  Scenario: TC-CU-06: Verify form validation when Email field is empty
    Given the user is on the Contact Us page
    When the user leaves the Email field empty
    And clicks Submit
    Then an error message "Email required" should appear
    And form submission should be prevented

  Scenario: TC-CU-07: Verify validation for Email missing dot (.)
    Given the user is on the Contact Us page
    When the user enters “test@mail” in the Email field
    And clicks Submit
    Then the system should display “Invalid email format”

  Scenario: TC-CU-08: Verify validation for Email missing '@'
    Given the user is on the Contact Us page
    When the user enters “testmail.com” in the Email field
    And clicks Submit
    Then an error “Invalid email format” should appear

  Scenario: TC-CU-09: Verify validation for Email missing username before @
    Given the user is on the Contact Us page
    When the user enters “@gmail.com” in the Email field
    And clicks Submit
    Then the system should display “Invalid email format”

  Scenario: TC-CU-10: Verify system rejects multiple invalid email formats
    Given the user is on the Contact Us page
    When the user tests the following invalid emails one by one:
      | Invalid Email |
      | mail@         |
      | mail@.com      |
      | mail@com      |
    Then the system should reject all invalid formats
    And display "Invalid email format" for each attempt

  Scenario: TC-CU-11: Verify validation for Message with only spaces
    Given the user is on the Contact Us page
    When the user enters only spaces ("   ") in the Message field
    And clicks Submit
    Then the system should show an error "Message invalid"
    And prevent form submission

  Scenario: TC-CU-12: Verify validation for Name with only symbols
    Given the user is on the Contact Us page
    When the user enters Name as “@@!!”
    And clicks Submit
    Then the system should display “Invalid name”
    And form submission should not occur

  Scenario: TC-CU-13: Verify validation for Name containing numbers
    Given the user is on the Contact Us page
    When the user enters “12345” in the Name field
    And clicks Submit
    Then the system should show “Invalid name”
    And reject submission

  Scenario: TC-CU-14: Verify validation for excessively long names
    Given the user is on the Contact Us page
    When the user enters a very long name (more than 200 characters)
    And clicks Submit
    Then the system should either trim input or show an error
    And prevent form submission

  Scenario: TC-CU-15: Verify validation for Subject with only symbols/spaces
    Given the user is on the Contact Us page
    When the user enters “###” in Subject field
    And clicks Submit
    Then the system should display “Invalid subject”
    And prevent form submission

  Scenario: TC-SUB-01: Verify successful email subscription with valid email
    Given the user is on the Homepage Subscription section
    When the user enters a valid email such as "test@mail.com" in the subscription box
    And clicks the Subscribe button
    Then the system should display the message “You have been subscribed successfully.”
    And the email should be recorded for future newsletters


  Scenario: TC-SUB-02: Verify system prevents subscription with invalid email format
    Given the user is on the Homepage Subscription section
    When the user enters an invalid email such as “test@”
    And clicks the Subscribe button
    Then the system should display the message “Invalid email address.”
    And no subscription should be recorded

  Scenario: TC-SUB-03: Verify system prevents subscription when email field is empty
    Given the user is on the Homepage Subscription section
    When the user leaves the email field empty
    And clicks the Subscribe button
    Then the system should display the message “Email is required.”
    And the subscription process should not proceed

  Scenario: TC-SUB-04: Verify system blocks emails missing domain suffix (.com)
    Given the user is on the Homepage Subscription section
    When the user enters “test@gmail”
    And clicks the Subscribe button
    Then the system should display the message “Invalid email address.”
    And the user should not be subscribed