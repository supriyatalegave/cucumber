Feature: orangehrm login

Scenario: verify orangehrm login with valid credential
Given launch gmail website
When enter email and password
And click on ligin button
Then orangehrm login should scucessfull
