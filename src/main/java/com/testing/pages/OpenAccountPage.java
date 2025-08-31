package com.testing.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OpenAccountPage {
    private WebDriver driver;

    @FindBy(linkText = "Open New Account")
    private WebElement openAccountLink;

    @FindBy(id = "type")
    private WebElement accountTypeDropdown;

    @FindBy(id = "fromAccountId")
    private WebElement fromAccountDropdown;

    @FindBy(css = "input.button")
    private WebElement openNewAccountButton;

    @FindBy(id = "newAccountId")
    private WebElement newAccountId;

    public OpenAccountPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void openNewAccount() {
        openAccountLink.click();
        openNewAccountButton.click();
    }

    public String getNewAccountId() {
        return newAccountId.getText();
    }
}

