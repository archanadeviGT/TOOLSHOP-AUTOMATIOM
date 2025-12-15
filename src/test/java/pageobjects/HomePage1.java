package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class HomePage1 {

    WebDriver driver;
    WebDriverWait wait;

    private By firstProduct = By.xpath("//img[@alt='Combination Pliers']");
    private By secondProduct = By.xpath("//img[@alt='Combination Pliers']");
    private By thirdProduct = By.xpath("//img[@alt='Long Nose Pliers']");

    public HomePage1(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public ProductPage1 clickFirstProduct() {
        wait.until(ExpectedConditions.elementToBeClickable(firstProduct)).click();
        return new ProductPage1(driver);
    }

    public ProductPage1 clickSecondProduct() {
        wait.until(ExpectedConditions.elementToBeClickable(secondProduct)).click();
        return new ProductPage1(driver);
    }

    public ProductPage1 clickThirdProduct() {
        wait.until(ExpectedConditions.elementToBeClickable(thirdProduct)).click();
        return new ProductPage1(driver);
    }
}
