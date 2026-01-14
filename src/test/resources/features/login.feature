Feature: Login functionality

  Scenario: Successful login (Positive)
    Given user is on login page
    When user enters username "validUser" and password "validPass"
    Then login should be successful

  Scenario: Login with invalid credentials (Negative)
    Given user is on login page
    When user enters username "wrongUser" and password "wrongPass"
    Then login should fail with message "Invalid credentials"

  Scenario: Login with empty fields (Boundary)
    Given user is on login page
    When user enters username "" and password ""
    Then login should fail with message "Fields cannot be empty"
