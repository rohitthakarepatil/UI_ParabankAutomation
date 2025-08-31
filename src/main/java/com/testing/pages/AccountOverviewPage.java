package com.testing.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AccountOverviewPage {
    private WebDriver driver;

    @FindBy(linkText = "Accounts Overview")
    private WebElement accountsOverviewLink;

    @FindBy(css = "table#accountTable")
    private WebElement accountsTable;

    public AccountOverviewPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void goToAccountsOverview() {
        accountsOverviewLink.click();
    }

    public boolean isAccountsTableDisplayed() {
        return accountsTable.isDisplayed();
    }
}

