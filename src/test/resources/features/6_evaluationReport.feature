#Author: Brayan Gomez and Ricardo Contreras
  Feature: Student assessment report
    As a student
    I want to access a final report with my evaluation and consolidated feedback
    So that I can understand my overall performance in the project

    Scenario: Download report in format PDF
      Given I have completed all the project deliverables.
      When I request the generation of the final report.
      Then  I am downloading a PDF file with the contents of the report.