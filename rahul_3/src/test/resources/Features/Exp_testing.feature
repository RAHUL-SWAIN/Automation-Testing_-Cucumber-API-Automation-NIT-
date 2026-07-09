Feature: Expected Testing
Background:
Given launch the application

@Smoketesting
Scenario: Verify Mobile
		Given Validate the mobile button
		When Close the active window
@Retesting		
Scenario: Verify Sell
	Given Validate the Sell button
	When Close the active window
	
@Regressiontesting
	Scenario: Verify All
	Given Validate the All button
	When Close the active window