package com.x.step_definitions;

import com.x.pages.EtsySearchPage;
import com.x.utilities.Driver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.Keys;

public class Etsy_StepDefinitions {
    EtsySearchPage esp = new EtsySearchPage();
    @Given("User is on {string}")
    public void user_is_on(String website) {
        Driver.getDriver().get(website);
    }
    @When("User types {string} in the search box")
    public void user_types_in_the_search_box(String item) {
        esp.searchBox.sendKeys(item);
    }
    @When("User clicks search button")
    public void user_clicks_search_button() {
        esp.searchButton.click();
    }
    @Then("User sees {string} is in the title")
    public void user_sees_is_in_the_title(String expectedTitle) {
        String actualTitle = Driver.getDriver().getTitle();
        Assert.assertEquals(expectedTitle, actualTitle);
    }
    @Then("User sees title is as expected.")
    public void userSeesTitleIsAsExpected() {
    }
}
