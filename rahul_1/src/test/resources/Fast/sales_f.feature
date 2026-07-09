Feature: Verify and validate the salesforce

Background: 
Given launch the  application

Scenario Outline: Validate the Expected
Given Enter valid <username> and <password>
Then clicks the salesforce login button

Examples:
|username       |password|
|abcd@gmail.com |sasdsdffg|
|dsads@gmail.com|qwerwewqw|
|lkfjf@gmail.com|poioeiiri|

