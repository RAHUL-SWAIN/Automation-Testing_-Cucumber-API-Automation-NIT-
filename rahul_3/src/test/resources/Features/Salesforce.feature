Feature: Verify and validate the salesforce credential

Background: 
Given launch the application 

Scenario Outline: Validate the expected
Given Enter valid <username> and <password>
Then click the salesforce login button

Examples: 
|    username          |   password    |
|asddfg@gmail.com      |hdgshgdsgdhsg  |
|fdsaqweer@gmail.com   |dfhdddjjdfjd   |
|asdd122fg@gmail.com   |hdgshgdsgdhsg  |
|fdsa@gmail.com        |dfhdddjjdfjd   |
|asddfg@gmail.com      |hdgshgdsgdhsg  |
|fdsa3232@gmail.com    |dfhdddjjdfjd   |
