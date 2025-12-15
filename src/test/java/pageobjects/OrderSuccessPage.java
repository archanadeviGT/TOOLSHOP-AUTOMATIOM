package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderSuccessPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locator for success message
    private By successMessage = By.xpath("//div[@class='help-block']");

    public OrderSuccessPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public boolean isSuccessMessageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage));
            boolean displayed = driver.findElement(successMessage).isDisplayed();
            System.out.println("Success message displayed: " + displayed);
            return displayed;
        } catch (Exception e) {
            System.out.println("Success message not found: " + e.getMessage());
            return false;
        }
    }
}
