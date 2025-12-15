package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Project {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://practicesoftwaretesting.com/");
        driver.manage().window().maximize();
        System.out.println("Site Opened");

        //  Create a wait object
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        //  Wait until "Sign in" link becomes clickable
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Sign in']"))).click();
        System.out.println("Signin clicked");

        //  Wait for email field
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email")))
            .sendKeys("311q4jdch9@cmhvzylmfc.com");
        System.out.println("entered email ID");

        //  Wait for password field
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")))
            .sendKeys("Register@8");
        System.out.println("Entered Password");

        driver.quit();
    }
}
