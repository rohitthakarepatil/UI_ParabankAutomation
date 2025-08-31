package com.testing.tests;

import com.testing.pages.LoginPage;
import com.testing.pages.AccountOverviewPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AccountOverviewTest extends BaseTest {
    @Test
    public void testAccountOverview() {
        new LoginPage(driver).login("john", "demo");
        AccountOverviewPage overviewPage = new AccountOverviewPage(driver);
        overviewPage.goToAccountsOverview();
        Assert.assertTrue(overviewPage.isAccountsTableDisplayed(), "Accounts table is not displayed.");
    }
}
