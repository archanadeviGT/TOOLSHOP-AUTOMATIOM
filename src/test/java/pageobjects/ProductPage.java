package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ProductPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By addToCartButton = By.xpath("//button[@id='btn-add-to-cart']");
    private By cartLogo = By.xpath("//a[@aria-label='cart']");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public ProductPage clickAddToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();
        System.out.println("Add to Cart clicked on Product Page");
        return this;
    }

    public CartPage clickCartLogo() {
        wait.until(ExpectedConditions.elementToBeClickable(cartLogo)).click();
        System.out.println("Cart logo clicked, navigating to Cart Page");
        return new CartPage(driver);
    }
}
