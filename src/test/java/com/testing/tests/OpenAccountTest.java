package com.testing.tests;

import com.testing.pages.LoginPage;
import com.testing.pages.OpenAccountPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OpenAccountTest extends BaseTest {
    @Test
    public void testOpenNewAccount() {
        new LoginPage(driver).login("john", "demo");
        OpenAccountPage openAccountPage = new OpenAccountPage(driver);
        openAccountPage.openNewAccount();
        String newAccountId = openAccountPage.getNewAccountId();
        Assert.assertNotNull(newAccountId, "New account was not created.");
    }
}

