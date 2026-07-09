Feature: Verify the amazon

Background: 
Given launch the application 

	Scenario: Verify Mobile
		Given Validate the mobile button
		When Close the active window

	Scenario: Verify Sell
	Given Validate the Sell button
	When Close the active window
	
	Scenario: Verify All
	Given Validate the All button
	When Close the active window
