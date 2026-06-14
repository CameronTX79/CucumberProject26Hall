Feature: Login Validation for HRMs Portal



  Scenario: Validation with empty username field
    When the user enters "" as username and "AdminPassword123" as password
    And clicks the login button
    Then the user should see the error message "Required" near the username field

  Scenario: Validation with empty password field
    When the user enters "Admin" as username and "" as password
    And clicks the login button
    Then the user should see the error message "Required" near the password field

  Scenario Outline: Validation with incorrect login credentials
    When the user enters "<username>" as username and "<password>" as password
    And clicks the login button
    Then the user should see the error message "Invalid credentials" displayed
    And the system should allow the user to clear inputs and try again

    Examples:

      | username | password    |
      | Invalid1 | AdminPass1  |
      | Admin    | WrongPass   |
      | WrongUser| Admin123    |
