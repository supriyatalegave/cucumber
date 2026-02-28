package Stepdefination;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class gmail_login {
@Given("user should create the account on gmail")
public void create_ac()
	{
		System.out.println(" Precondition: user created the account");
	}

@When("launch gmail website")
public void login_steps()
{
	System.out.println("test steps: user performed all the steps");
}
@And("enter email and password")
public void login_step1()
{
	System.out.println("enter email ");
}
@And("click on ligin button")
public void login_stpe2()
{
	System.out.println(" login button working");
}

@Then("login should be successfull")
public void login_button()
{
	System.out.println("Expected result: login scucessfull");
}
}
