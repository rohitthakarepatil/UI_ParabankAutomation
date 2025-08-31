package com.testing.tests;

import com.testing.pages.LoginPage;
import com.testing.pages.TransferFundsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TransferFundsTest extends BaseTest {
    @Test
    public void testTransferFunds() {
        new LoginPage(driver).login("john", "demo");
        TransferFundsPage transferFundsPage = new TransferFundsPage(driver);
        transferFundsPage.transferFunds("100");
        String confirmation = transferFundsPage.getConfirmationMessage();
        Assert.assertTrue(confirmation.contains("was successfully transferred"), "Transfer failed or confirmation missing.");
    }
}

