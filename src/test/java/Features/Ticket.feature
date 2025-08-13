Feature: Ticket Booking Page Validations

  Background:
    Given User is on the Ticket Booking Page

  Scenario: Verify phone number field restricts input to exactly 10 digits
    When User enters a phone number with less than or more than 10 digits
    And Clicks the Submit button
    Then An error message should be displayed indicating phone number must be 10 digits

  Scenario: Verify date field accepts only valid formats
    When User enters an invalid date format in the date field
    And Clicks the Submit button
    Then An error message should be shown indicating the correct date format is required

  Scenario: Prevent form submission if number of passengers is zero or empty
    When User leaves the number of passengers field empty or enters zero
    And Clicks the Submit button
    Then Form should not be submitted and an error message should appear

  Scenario: Reset button prompts confirmation before clearing form
    When User clicks on the Reset button
    Then A confirmation popup should appear asking if the user wants to clear the form

  Scenario: Successful ticket booking with valid data
    When User fills all the required fields with valid data
    And Clicks the Submit button
    Then Booking should be successful and a confirmation message should appear

  Scenario: Prevent form submission if any mandatory field is left empty
    When User leaves one or more mandatory fields empty
    And Clicks the Submit button
    Then The form should not submit and respective field error messages should appear
