Feature: Verify the amazon

Background:
Given launch the  application

Scenario: Verify Mobile 
Given Validate the mobile button
When Close Active window

Scenario: Verify Shell
Given validate the shell button
When Close Active window

Scenario: Verify Search bar
Given Enter the data in Search bar
When click on Serch button in amazon
Then Close Active window
