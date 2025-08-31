package com.testing.tests;

import com.testing.pages.LoginPage;
import com.testing.pages.TransferFundsPage;
import com.testing.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TransferFundsTest extends BaseTest {
    @Test
    public void testTransferFunds() {
        String username = ConfigReader.get("username");
        String password = ConfigReader.get("password");
        new LoginPage(driver).login(username, password);
        TransferFundsPage transferFundsPage = new TransferFundsPage(driver);
        transferFundsPage.transferFunds("100");
        String confirmation = transferFundsPage.getConfirmationMessage();
        Assert.assertTrue(confirmation.contains("was successfully transferred"), "Transfer failed or confirmation missing.");
    }
}
