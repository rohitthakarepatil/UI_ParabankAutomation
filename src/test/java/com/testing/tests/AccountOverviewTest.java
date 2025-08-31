package com.testing.tests;

import com.testing.pages.LoginPage;
import com.testing.pages.AccountOverviewPage;
import com.testing.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AccountOverviewTest extends BaseTest {
    @Test
    public void testAccountOverview() {
        String username = ConfigReader.get("username");
        String password = ConfigReader.get("password");
        new LoginPage(driver).login(username, password);
        AccountOverviewPage overviewPage = new AccountOverviewPage(driver);
        overviewPage.goToAccountsOverview();
        Assert.assertTrue(overviewPage.isAccountsTableDisplayed(), "Accounts table is not displayed.");
    }
}
