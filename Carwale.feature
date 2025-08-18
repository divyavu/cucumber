Feature: Carwale website access
Scenario:To test the carwale application

Given I load the url "https://www.carwale.com/"
And Click on Used
And Select the City as Chennai
And Select budget min (8L) and max(12L) and Click Search
And Select Cars with Photos under Only Show Cars With
And Select Manufacturer as "Hyundai" 
And Select Fuel Type as Petrol
And Select Best Match as "KM: Low to High"
When click on the car with least KM
And Print all the details 
Then Close the browser.