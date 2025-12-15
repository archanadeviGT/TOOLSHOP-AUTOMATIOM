package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

//import pageobjects.LoginPage;

public class Homepage {

    WebDriver driver;
    WebDriverWait wait;

    private By signInButton = By.xpath("//a[normalize-space()='Sign in']");
    
    private By productLink = By.xpath("//img[@alt='Combination Pliers']");

    public Homepage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    /*public LoginPage clickSignIn() {
        WebElement signIn = wait.until(ExpectedConditions.elementToBeClickable(signInButton));
        signIn.click();
        System.out.println("Sign In clicked");

        return new LoginPage(driver);
    }*/
    public LoginPage clickSignIn() {
        wait.until(ExpectedConditions.elementToBeClickable(signInButton)).click();
        System.out.println("Sign In clicked");
        return new LoginPage(driver);
    }

 // New method to click product from homepage
    public ProductPage clickProductFromHomepage() {
        WebElement product = wait.until(ExpectedConditions.elementToBeClickable(productLink));
        product.click();
        System.out.println("Product clicked from homepage");
        return new ProductPage(driver);
    }
}
