package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CartPage1 {

    WebDriver driver;
    WebDriverWait wait;

    private By removeFirstProductButton = By.xpath("//a[@class='btn btn-danger']//fa-icon[@class='ng-fa-icon']//*[name()='svg']");
   // private By cartItemCount = By.xpath("//span[@class='cart-count']");
    private By proceedToCheckoutButton = By.xpath("//div[@class='d-flex justify-content-between ng-star-inserted']//button[@type='button'][normalize-space()='Proceed to checkout']");

    public CartPage1(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void removeFirstProduct() {
        wait.until(ExpectedConditions.elementToBeClickable(removeFirstProductButton)).click();
    }

   /* public String getCartCount() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartItemCount)).getText();
    }
*/
    public void proceedToCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(proceedToCheckoutButton)).click();
    }
}
