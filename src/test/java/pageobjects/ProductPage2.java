package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ProductPage2 {

    WebDriver driver;
    WebDriverWait wait;

    private By addToCartButton = By.xpath("//button[@id='btn-add-to-cart']");
    private By cartIcon = By.xpath("//a[@aria-label='cart']");

    public ProductPage2(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void addToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();
        System.out.println("Product added to cart");
    }

    public CartPage2 goToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
        System.out.println("Navigated to cart page");
        return new CartPage2(driver);
    }
}
