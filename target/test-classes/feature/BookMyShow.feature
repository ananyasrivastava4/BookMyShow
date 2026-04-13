Feature: BookMyShow Automation

Scenario: Display sports activities
Given User launches application
When User navigates to sports page
Then Display sports list

Scenario: Extract movie languages
Given User launches application
When User navigates to movie section
Then Extract languages

Scenario: Invalid Google Login
Given User launches application
When User clicks sign in
And User enters invalid google credentials
Then Capture error message


