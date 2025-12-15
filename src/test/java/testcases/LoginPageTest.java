package testcases;

import org.testng.annotations.Test;
import pageobjects.Homepage;
import pageobjects.LoginPage;
import utils.BaseTest;

public class LoginPageTest extends BaseTest {

    @Test(priority = 1)
    public void testValidLogin() {

        // Step 1: Open Homepage
        Homepage home = new Homepage(driver);
        System.out.println("Website opened");

        // Step 2: Click Sign In to go to LoginPage
        LoginPage login = home.clickSignIn();
        System.out.println("Navigated to Login Page");

        // Step 3: Enter valid email and password
        login.enterEmail("qyjinaty@forexzig.com");  // replace with valid email
        login.enterPassword("Register@8");           // replace with valid password

        // Step 4: Click Login button
        login.clickLogin();
        System.out.println("Login attempted with valid credentials");

        // Optional Step 5: Verify successful login
        // This depends on your application: maybe check for a welcome message, dashboard, or logout button
        // Example (pseudo-code, adapt locator):
        // boolean isLoggedIn = driver.findElement(By.xpath("//a[text()='Logout']")).isDisplayed();
        // Assert.assertTrue(isLoggedIn, "Login was not successful with valid credentials");
    }
}
