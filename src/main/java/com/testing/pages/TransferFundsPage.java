package com.testing.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TransferFundsPage {
    private WebDriver driver;

    @FindBy(linkText = "Transfer Funds")
    private WebElement transferFundsLink;

    @FindBy(id = "amount")
    private WebElement amountField;

    @FindBy(id = "fromAccountId")
    private WebElement fromAccountDropdown;

    @FindBy(id = "toAccountId")
    private WebElement toAccountDropdown;

    @FindBy(css = "input.button")
    private WebElement transferButton;

    @FindBy(css = "div#rightPanel p")
    private WebElement transferConfirmation;

    public TransferFundsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void transferFunds(String amount) {
        transferFundsLink.click();
        amountField.clear();
        amountField.sendKeys(amount);
        transferButton.click();
    }

    public String getConfirmationMessage() {
        return transferConfirmation.getText();
    }
}

