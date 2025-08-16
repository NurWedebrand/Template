package com.x.pages;

import com.x.utilities.Driver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EtsySearchPage {
    public EtsySearchPage(){
        PageFactory.initElements(Driver.getDriver(),this);
    }
    @FindBy (css = "input#global-enhancements-search-query")
    public WebElement searchBox;

    @FindBy (xpath = "//button[@aria-label='Search']")
    public WebElement searchButton;
}
