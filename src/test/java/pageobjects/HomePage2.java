package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class HomePage2 {

    WebDriver driver;
    WebDriverWait wait;

    private By firstProduct = By.xpath("//img[@alt='Combination Pliers']");
    private By secondProduct = By.xpath("//img[@alt='Pliers']");

    public HomePage2(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public ProductPage2 clickFirstProduct() {
        wait.until(ExpectedConditions.elementToBeClickable(firstProduct)).click();
        System.out.println("First product selected");
        return new ProductPage2(driver);
    }

    public ProductPage2 clickSecondProduct() {
        wait.until(ExpectedConditions.elementToBeClickable(secondProduct)).click();
        System.out.println("Second product selected");
        return new ProductPage2(driver);
    }
}
