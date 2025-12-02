#Author: Brayan Gomez and Ricardo Contreras

  Feature: Feedback responses
    As a student
    I want to reply to my teachers’ feedback
    So that I can clarify doubts about my work

    Scenario: Successful response to feedback
      Given I access the details of a delivery as Student
      When I write a reply
      Then I can see my response with name, date, and time.

