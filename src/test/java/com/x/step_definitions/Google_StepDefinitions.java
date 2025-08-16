package com.x.step_definitions;
import com.x.pages.GoogleSearchPage;
import com.x.utilities.BrowserUtil;
import com.x.utilities.Driver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.Keys;

public class Google_StepDefinitions {

    GoogleSearchPage gsp = new GoogleSearchPage();
    @Given("user is on  {string}")
    public void user_is_on(String website) {
        Driver.getDriver().get(website);
    }
    @When("user types {string} in the search box and hits enter")
    public void userTypesInTheSearchBoxAndHitsEnter(String input) {
        BrowserUtil.waitFor(3);
        gsp.searchBox.sendKeys(input + Keys.ENTER);
        BrowserUtil.waitFor(3);
    }

    @Then("user sees {string} in the title")
    public void user_sees_in_the_title(String expectedTitle) {
        String actualTitle = Driver.getDriver().getTitle();
        Assert.assertEquals(expectedTitle, actualTitle);
    }


}
