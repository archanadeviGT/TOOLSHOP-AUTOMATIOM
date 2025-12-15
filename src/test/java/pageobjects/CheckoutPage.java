
package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class CheckoutPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By proceedToCheckoutButton = By.xpath("//div[@class='d-flex justify-content-between ng-star-inserted']//button[@type='button'][normalize-space()='Proceed to checkout']");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public BillingAddressPage clickProceedToCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(proceedToCheckoutButton)).click();
        System.out.println("Proceed to checkout clicked on CheckoutPage (after login).");
        return new BillingAddressPage(driver);
    }
}
