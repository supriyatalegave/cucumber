Feature: Gmail Login

Scenario: verify that login successfull when user enter valid email and password
Given user should create the account on gmail
When launch gmail website 
And enter email and password  
And click on ligin button 
Then login should be successfull