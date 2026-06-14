Feature: Add Employee


  Scenario: Add an employee without providing a manual Employee ID
    When the user inputs "John" as first name, "M" as middle name, and "Doe" as last name
    And leaves the Employee ID field blank
    And clicks the save button
    Then the employee record is saved and a unique ID is automatically generated
    And the user validates that the employee "John Doe" with the generated ID exists in the database

  Scenario: Add an employee with a specified custom Employee ID
    When the user inputs "Jane" as first name, "" as middle name, and "Smith" as last name
    And provides a unique custom Employee ID "99451"
    And clicks the save button
    Then the employee record is saved with ID "99451"
    And the user validates that the employee "Jane Smith" with ID "99451" exists in the database
