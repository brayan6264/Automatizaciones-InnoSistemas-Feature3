#Author: Brayan Gomez and Ricardo Contreras
  Feature: Feedback on submissions
    As a student
    I want to receive the teacher’s feedback on my submissions
    So that I can understand how to improve my work


  Scenario: View existing comments
    Given I am on the student screen.
    When  I access the details of a delivery
    Then I can see all the comments made on my delivery.