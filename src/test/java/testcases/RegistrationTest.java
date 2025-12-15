package testcases;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.annotations.Test;
import pageobjects.Homepage;
import pageobjects.LoginPage;
import pageobjects.RegistrationPage;
import utils.BaseTest;

//import java.util.List;

public class RegistrationTest extends BaseTest {

    @Test(priority = 1)
    public void positiveRegistrationTest() {

        Homepage home = new Homepage(driver);
        LoginPage login = home.clickSignIn();
        RegistrationPage reg = login.clickRegisterYourAccount();

        reg.enterFirstName("Amal")
           .enterLastName("N")
           .enterDOB("1990-11-14") // YYYY-MM-DD format
           .enterStreet("Kerala")
           .enterPostalCode("678009")
           .enterCity("Kottayam")
           .enterState("Kerala")
           .enterCountry("India")
           .enterPhone("0501234567")
           .enterEmail("pulezacy@forexzig.com")
           .enterPassword("Register@8")
           .clickRegister();

        System.out.println(" Positive registration completed successfully.");
    }

    @Test(priority = 2)
    public void negativeInvalidDOBTest() throws Exception {  // add throws Exception
        Homepage home = new Homepage(driver);
        LoginPage login = home.clickSignIn();
        RegistrationPage reg = login.clickRegisterYourAccount();

        reg.enterFirstName("Amal")
           .enterLastName("N")
           .enterDOB("14/11/1990") // Invalid format
           .enterEmail("testuser@example.com")
           .clickRegister();

        String errorMessage = reg.getErrorBannerMessage();
        System.out.println("Invalid DOB Error: " + errorMessage);

        // Take screenshot
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File dest = new File("D:\\Selenium-Screenshots\\invalid_dob.png");
        FileUtils.copyFile(src, dest);  // no more compilation error

        System.out.println("Screenshot saved at: D:\\Selenium-Screenshots\\invalid_dob.png");
    }


    @Test(priority = 3)
    public void negativeInvalidPhoneTest() {

        Homepage home = new Homepage(driver);
        LoginPage login = home.clickSignIn();
        RegistrationPage reg = login.clickRegisterYourAccount();

        reg.enterFirstName("Arun")
           .enterLastName("K")
           .enterDOB("1992-01-01")
           .enterStreet("Palakkad")
           .enterPostalCode("678001")
           .enterCity("Palakkad")
           .enterState("Kerala")
           .enterCountry("India")
           .enterPhone("abcd1234") // Invalid phone number
           .enterEmail("arun.test@example.com")
           .enterPassword("Test@123")
           .clickRegister();

        // Capture the phone validation error message
        String phoneError = reg.getPhoneErrorMessage(); // Make sure this method exists in RegistrationPage
        System.out.println(" Invalid Phone Number Error: " + phoneError);
    }

}


