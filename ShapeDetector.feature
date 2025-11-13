
Feature: Check the Shape of the Given Object

    Scenario: Verify if the object is a square
        Given I have an object with shape "square"
        When I check the shape of the object
        Then the shape should be "square"

    Scenario: Verify if the object is a triangle
        Given I have an object with shape "triangle"
        When I check the shape of the object
        Then the shape should be "triangle"