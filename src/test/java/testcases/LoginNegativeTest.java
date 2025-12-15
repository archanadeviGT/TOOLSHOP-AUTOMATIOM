package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageobjects.Homepage;
import pageobjects.LoginPage;
import utils.BaseTest;

public class LoginNegativeTest extends BaseTest {

    @Test(priority = 1)
    public void testInvalidEmail() {
        Homepage home = new Homepage(driver);
        LoginPage login = home.clickSignIn();

        login.enterEmail("wrongemail@test.com");
        login.enterPassword("Register@8");
        login.clickLogin();

        String error = login.getLoginErrorMessage();
        Assert.assertTrue(error.contains("Invalid"), "Error message not shown for invalid email!");
        System.out.println("Wrong EmailID");
    }

    @Test(priority = 2)
    public void testInvalidPassword() {
        Homepage home = new Homepage(driver);
        LoginPage login = home.clickSignIn();

        login.enterEmail("qyjinaty@forexzig.com");
        login.enterPassword("WrongPass123");
        login.clickLogin();

        String error = login.getLoginErrorMessage();
        Assert.assertTrue(error.contains("Invalid"), "Error message not shown for invalid password!");
        System.out.println("Wrong Password");
    }

    @Test(priority = 3)
    public void testEmptyEmail() {
        Homepage home = new Homepage(driver);
        LoginPage login = home.clickSignIn();

        login.enterEmail("");
        login.enterPassword("Register@8");
        login.clickLogin();

        String error = login.getLoginErrorMessage();
        Assert.assertTrue(error.toLowerCase().contains("email"), "Error for empty email not shown!");
        System.out.println("Empty Email Field");
    }

    @Test(priority = 4)
    public void testEmptyPassword() {
        Homepage home = new Homepage(driver);
        LoginPage login = home.clickSignIn();

        login.enterEmail("qyjinaty@forexzig.com");
        login.enterPassword("");
        login.clickLogin();

        String error = login.getLoginErrorMessage();
        Assert.assertTrue(error.toLowerCase().contains("password"), "Error for empty password not shown!");
        System.out.println("Empty Pssword Field");
    }

    @Test(priority = 5)
    public void testBothFieldsEmpty() {
        Homepage home = new Homepage(driver);
        LoginPage login = home.clickSignIn();

        login.enterEmail("");
        login.enterPassword("");
        login.clickLogin();

        String error = login.getLoginErrorMessage();
        Assert.assertTrue(error.length() > 0, "Error message missing for empty fields!");
        System.out.println("Both The Fields are Empty ");
    }
}


