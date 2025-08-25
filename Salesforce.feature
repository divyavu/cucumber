Feature:To test the Salesforce application

Background:
Given Load the url "https://ability-velocity-2972.my.salesforce.com/"
And Enter the username " divya.avudaiappan-7fk1@force.com " and password " Layaver18$ "
And login to the application
And click the App Launcher
And Click the leads 
And click the new button

Scenario Outline: To test the lead functionality
And enter the first name "<first name>"
And enter the last name "<last name>"
And enter the company name "<company>"
When click save
Then the entered lead is displayed
And close the application 

Examples:
|first name|last name|company|
|test|abc|infosys|
|test1|xyz|tcs|

