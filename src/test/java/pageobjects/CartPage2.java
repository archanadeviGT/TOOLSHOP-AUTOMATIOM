package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CartPage2 {

    WebDriver driver;
    WebDriverWait wait;

    private By proceedToCheckoutButton = By.xpath("//button[text()='Proceed to checkout']");

    public CartPage2(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

   public CheckoutPage2 clickProceedToCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(proceedToCheckoutButton)).click();
        System.out.println("Clicked Proceed to Checkout");
        return new CheckoutPage2(driver);
    }
}
