#Author: Brayan Gomez and Ricardo Contreras
  Feature: Send Feedback (teacher)
    As a teacher
    I want to send real-time feedback on partial submissions
    So that students can improve their projects before the final delivery

  Scenario: Feedback sent successfully
    Given I have successfully logged in and I am visualizing the partial delivery of a piece of equipment.
    When I write and send feedback.
    Then I can view my feedback with the date, time, and author.
