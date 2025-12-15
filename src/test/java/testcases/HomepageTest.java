package testcases;

import org.testng.annotations.Test;
import pageobjects.Homepage;
import pageobjects.LoginPage;
import utils.BaseTest;

public class HomepageTest extends BaseTest {

    @Test(priority = 1)
    public void testGoToRegisterPage() {

        Homepage home = new Homepage(driver);
        System.out.println("Website opened");

        LoginPage login = home.clickSignIn();
        System.out.println("Navigated to Login Page");

        login.clickRegisterYourAccount();
        System.out.println("'Register your account' clicked");
    }
}
