package com.x.step_definitions;
import com.x.pages.HerokuLoginPage;
import com.x.utilities.Driver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;

public class Heroku_StepDefinitions {
    HerokuLoginPage loginPage = new HerokuLoginPage();

    @Given("the user is on the login page")
    public void the_user_is_on_the_login_page() {
        Driver.getDriver().get("https://the-internet.herokuapp.com/login");

    }

    @When("the user enters the username {string} and the password {string}")
    public void the_user_enters_the_username_and_the_password(String username, String password) {
        loginPage.username.sendKeys(username);
        loginPage.password.sendKeys(password);
    }

    @When("clicks the login button")
    public void clicks_the_login_button() {
        loginPage.submitButton.click();

    }

    @Then("the user should be redirected to {string} page")
    public void the_user_should_be_redirected_to_page(String expectedTitle) {
        String actualTitle = Driver.getDriver().getTitle();
        Assert.assertEquals(expectedTitle, actualTitle);

    }

    @Then("the user should see the succes message {string}")
    public void the_user_should_see_the_succes_message(String expectedSuccessMessage) {
        String actualSuccessMessage = loginPage.successMessage.getText();
        Assert.assertTrue(actualSuccessMessage.contains(expectedSuccessMessage));
    }

    @Then("the user should see the error message {string}")
    public void the_user_should_see_the_error_message(String expectedErrorMessage) {
        String actualErrorMessage = loginPage.errorMessage.getText();
        Assert.assertTrue(actualErrorMessage.contains(expectedErrorMessage));
    }

}
