@tag
Feature: purchase the order from Ecommers Website
I want to use this template for my feature file 


Background:
Given I landed on Ecommerce page

@tag2
Scenario Outline: Positive test of submitting the order
Given Login with username <UserID> and Password <Password>
When I add product <ProductName> to cart
And Checkout <ProductName> and submit the order
Then "THANKYOU FOR THE ORDER." message is displayed on confirmation page





Examples:

|UserID              |Password |productName|
|zoomtestt@gmail.com|ndia@12345|ADIDAS ORIGINAL|
 