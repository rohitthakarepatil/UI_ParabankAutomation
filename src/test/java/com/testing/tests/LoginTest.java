package com.testing.tests;

import com.testing.pages.LoginPage;
import com.testing.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    @Test
    public void testValidLogin() {
        String username = ConfigReader.get("username");
        String password = ConfigReader.get("password");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);
        String title = driver.getTitle();
        Assert.assertTrue(title.contains("ParaBank"), "Login failed or title mismatch");
        System.out.println("Login successful, title: " + title);
    }
}

