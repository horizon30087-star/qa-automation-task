package com.amira.stepdefinitions;

import io.cucumber.java.en.*;

public class LoginSteps {

    @Given("user is on login page")
    public void userIsOnLoginPage() {
        System.out.println("Login Page Opened");
    }

    @When("user enters invalid username and password")
    public void enterInvalidCredentials() {
        System.out.println("Invalid Credentials");
    }

    @And("clicks login button")
    public void clickLoginButton() {
        System.out.println("Login Clicked");
    }

    @Then("error message should be displayed")
    public void errorMessageDisplayed() {
        System.out.println("Error Displayed");
    }
}