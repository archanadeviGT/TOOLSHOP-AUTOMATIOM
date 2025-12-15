package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class BillingAddressPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By proceedToCheckout = By.xpath("//div[@class='col-md-6 offset-md-3 login-form-1']//div[@class='float-end']");

    public BillingAddressPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public PaymentPage clickProceedToCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(proceedToCheckout)).click();
        System.out.println("Proceed to checkout clicked on Billing Page");
        return new PaymentPage(driver);
    }
}
