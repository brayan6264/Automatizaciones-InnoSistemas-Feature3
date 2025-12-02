#Author: Brayan Gomez and Ricardo Contreras
  Feature: Authorization to access projects
    As a teacher or student
    I want to access only the projects where I have authorization
    So that I can protect the information and prevent unauthorized access

  Scenario: Authorized access
    Given I have successfully logged in as a teacher.
    When  I am trying to access an authorized project.
    Then I can view the project content.