package com.testing.tests;

import com.testing.pages.LoginPage;
import com.testing.pages.OpenAccountPage;
import com.testing.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OpenAccountTest extends BaseTest {
    @Test
    public void testOpenNewAccount() {
        String username = ConfigReader.get("username");
        String password = ConfigReader.get("password");
        new LoginPage(driver).login(username, password);
        OpenAccountPage openAccountPage = new OpenAccountPage(driver);
        openAccountPage.openNewAccount();
        String newAccountId = openAccountPage.getNewAccountId();
        Assert.assertNotNull(newAccountId, "New account was not created.");
    }
}
