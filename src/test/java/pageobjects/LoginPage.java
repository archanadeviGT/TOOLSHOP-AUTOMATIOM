package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    private By registerAccountLink = By.xpath("//a[@aria-label='Register your account']");
    private By emailAddressField = By.xpath("//input[@id='email']");
    private By passwordField = By.xpath("//input[@id='password']");
    private By loginButton = By.xpath("//input[@value='Login']"); 

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ✅ Correct single method
    public RegistrationPage clickRegisterYourAccount() {
        wait.until(ExpectedConditions.elementToBeClickable(registerAccountLink)).click();
        System.out.println("Clicked on 'Register your account'");
        return new RegistrationPage(driver);  // returns the RegistrationPage object
    }

    public void enterEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailAddressField)).sendKeys(email);
        System.out.println("Email entered");
    }

    public void enterPassword(String pwd) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField)).sendKeys(pwd);
        System.out.println("Password entered");
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
        System.out.println("Login button clicked");
    }
    private By loginErrorMessage = By.xpath("//div[contains(@class,'alert')]");

    public String getLoginErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(loginErrorMessage)).getText();
    }

}
