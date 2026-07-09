Feature: Expected Testing 

Background: 
Given launch the  application

@Retesting
Scenario: Verify Mobile 
Given Validate the mobile button
When Close Active window

@Smoketesting
Scenario: Verify Shell
Given validate the shell button
When Close Active window

@Regression
Scenario: Verify Search bar
Given Enter the data in Search bar
When click on Serch button in amazon
Then Close Active window
