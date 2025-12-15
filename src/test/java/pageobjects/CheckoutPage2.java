package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CheckoutPage2 {

    WebDriver driver;
    WebDriverWait wait;

    private By emailField = By.xpath("//input[@id='email']");
    private By passwordField = By.xpath("//input[@id='password']");
    private By loginButton = By.xpath("//input[@value='Login']");
    private By proceedToCheckoutButton = By.xpath("//div[@class='float-end ng-star-inserted']//button[@type='button'][normalize-space()='Proceed to checkout']");
    private By billingProceedButton = By.xpath("//div[@class='float-end']//button[@type='button'][normalize-space()='Proceed to checkout']");
    
    public CheckoutPage2(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void login(String email, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField)).sendKeys(email);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(loginButton).click();
        System.out.println("Logged in for checkout");
    }

    public void placeOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(proceedToCheckoutButton)).click();
        System.out.println("Order placed successfully");
    }
    public void clickProceedToCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(proceedToCheckoutButton)).click();
        System.out.println("Clicked Proceed to checkout on checkout page");
    }
 // Method to click it
    public void clickBillingProceedToCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(billingProceedButton)).click();
        System.out.println("Clicked Proceed to Checkout on billing page");
    }
}
