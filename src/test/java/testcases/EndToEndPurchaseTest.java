
package testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageobjects.*;
import utils.BaseTest;

import java.time.Duration;

public class EndToEndPurchaseTest extends BaseTest {

    @Test
    public void testFullPurchaseFlow() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // 1️ Open Homepage
        driver.get("https://practicesoftwaretesting.com/");
        driver.manage().window().maximize();
        System.out.println("Homepage opened");

        // 2️ Select Product
        WebElement product = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//img[@alt='Combination Pliers']")));
        product.click();
        System.out.println("Product page opened");

        // 3️ Add to Cart
        WebElement addToCart = wait.until(ExpectedConditions.elementToBeClickable(
                By.id("btn-add-to-cart")));
        addToCart.click();
        System.out.println("Product added to cart");

        // 4️ Go to Cart Page
        WebElement cartIcon = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[@aria-label='cart']")));
        cartIcon.click();
        System.out.println("Cart page opened");

        // 5️ Proceed to Checkout → Login
        WebElement proceedToCheckoutBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@class='d-flex justify-content-between ng-star-inserted']//button[normalize-space()='Proceed to checkout']")));
        proceedToCheckoutBtn.click();
        System.out.println("Sign in / Checkout Login page opened");

        // 6️ Login
        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email")));
        WebElement password = driver.findElement(By.id("password"));
        WebElement loginBtn = driver.findElement(By.xpath("//input[@value='Login']"));

        username.sendKeys("qyjinaty@forexzig.com"); // Use valid test user
        password.sendKeys("Register@8");
        loginBtn.click();
        System.out.println("Logged in successfully");

        // 7️ Checkout → Billing
        WebElement checkoutProceedBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@class='float-end ng-star-inserted']//button[normalize-space()='Proceed to checkout']")));
        checkoutProceedBtn.click();
        System.out.println("Billing page opened");

        // 8️ Billing → Payment
        WebElement billingProceedBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@class='float-end']//button[normalize-space()='Proceed to checkout']")));
        billingProceedBtn.click();
        System.out.println("Payment page opened");

        // 9️ Fill Payment Details
        PaymentPage payment = new PaymentPage(driver);

        OrderSuccessPage success = payment.selectPaymentMethod("Bank Transfer")
                .enterBankName("ICICI Bank")
                .enterAccountName("Amal N")
                .enterAccountNumber("1234567890")
                .clickConfirm();

        // 10. Validate Order Success
        Assert.assertTrue(success.isSuccessMessageDisplayed(),
                "Payment success message NOT displayed!");
        System.out.println("Order placed successfully");
    }
}



