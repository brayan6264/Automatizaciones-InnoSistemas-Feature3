#Author: Brayan Gomez and Ricardo Contreras.
  Feature: Login with institutional credentials
    As a student
    I want to log in with my institutional username and password
    So that I can securely access the platform and manage my projects

  Scenario: Successful Authentication
    Given I am on the login screen.
    When Enter a valid username and password.
    Then It redirects me to my main dashboard.

  Scenario: Manual logout
      Given I have successfully logged in.
      When I use the logout option.
      Then I am redirected to the login screen..

  Scenario: Incorrect credentials
    Given I am on the login screen.
    When Enter incorrect credentials.
    Then I see a message saying that the username or password is incorrect.

