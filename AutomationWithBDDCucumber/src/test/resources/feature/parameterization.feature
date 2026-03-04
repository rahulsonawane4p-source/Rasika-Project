Feature: Testing GURU99 demo site

Scenario: Verify the form

Given User is on Demo Form page

When user is Verifying the title of the page

Then User enters the personal INFO
|First Name|Rasika|
|Last Name|Sonawane|
|Phone Number|9856742315|
|Email ID|rasika@gmail.com|

Then Close the Session


 