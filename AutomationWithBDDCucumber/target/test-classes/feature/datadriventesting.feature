Feature: Testing Contact List App 

Scenario Outline: Testing validity of Credentials


Given User is on login page

When user is providing "<UserName>" & "<Password>"

Then   User click on Submit button

Then Verifying the title of the page


Examples:
|UserName|Password|
|rasikasonawane73@gmail.com|Rasika@123|
|rasikasonawane73@gmail.com|Rasika@|
|rasikasonawane@gmail.com|Rasika@123|


