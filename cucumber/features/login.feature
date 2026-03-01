Feature: User Login
# Scenario: Login Using valid Credentials
# Given User is on the Login Page
# When User Enters Valid Credentials (username:"Mohan", password:"123")
# Then User should be loggedin in to the website
# Scenario: Login Using invalid Credentials
# Given User is on the Login Page
# When User Enters invalid Credentials (username:"RAM", password:"000")
# Then User should not be loggedin in to the website

 Scenario: Login Using valid Credentials
    Given User is on the Login Page
    When User Enters Valid Credentials
      | username | password |
      | ram      | 1        |
      | sam      | 2        |
    Then User should be loggedin in to the website
