# ParaBank UI Automation Framework

This project is a robust, maintainable Selenium + TestNG automation framework for the [ParaBank demo application](https://parabank.parasoft.com/parabank/index.htm). It follows best practices such as the Page Object Model (POM), utility classes, and modular test design.

## Features
- **Automated Happy Path Scenarios:**
  - User Login
  - Open New Account
  - Transfer Funds
  - View Account Overview
- **Page Object Model:** Each page is represented by a dedicated class for maintainability.
- **Reusable WebDriver Management:** Centralized driver setup/teardown using WebDriverManager.
- **TestNG Integration:** Structured, parallelizable test execution and reporting.

## Project Structure
```
├── pom.xml
├── testng.xml
├── src
│   ├── main
│   │   └── java
│   │       └── com.testing
│   │           ├── pages
│   │           │   ├── LoginPage.java
│   │           │   ├── OpenAccountPage.java
│   │           │   ├── TransferFundsPage.java
│   │           │   └── AccountOverviewPage.java
│   │           └── utils
│   │               └── WebDriverFactory.java
│   └── test
│       └── java
│           └── com.testing.tests
│               ├── BaseTest.java
│               ├── LoginTest.java
│               ├── OpenAccountTest.java
│               ├── TransferFundsTest.java
│               └── AccountOverviewTest.java
```

## Prerequisites
- Java 17 or higher (Java 22 recommended)
- Maven 3.6+
- Chrome browser (latest)

## Setup Instructions
1. **Clone the repository**
2. **Install dependencies:**
   ```
   mvn clean install
   ```
3. **Run the test suite:**
   ```
   mvn test -DsuiteXmlFile=testng.xml
   ```
   Or use your IDE's TestNG runner.

## How It Works
- **WebDriverFactory** uses WebDriverManager to automatically manage the ChromeDriver binary.
- **BaseTest** sets up and tears down the browser for each test.
- **Page Objects** encapsulate all UI interactions for each page.
- **Test Classes** perform end-to-end happy path flows and assert expected outcomes.

## Adding More Tests
1. Create a new Page Object in `src/main/java/com/testing/pages/` if needed.
2. Add a new test class in `src/test/java/com/testing/tests/` extending `BaseTest`.
3. Add your test to `testng.xml` if you want it included in the suite.

## Example Test: Login
```
public class LoginTest extends BaseTest {
    @Test
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("john", "demo");
        String title = driver.getTitle();
        Assert.assertTrue(title.contains("ParaBank"), "Login failed or title mismatch");
    }
}
```

## Troubleshooting
- **WebDriverFactory not found?** Ensure your IDE has reindexed after `mvn clean install`.
- **Driver issues?** Make sure Chrome is installed and up to date.
- **Element not found?** The ParaBank demo site may be slow or temporarily down; try again later.

## Contribution
Feel free to fork and submit pull requests for improvements or new features.

## License
This project is for demo and educational purposes only.

