/*package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class PaymentPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By paymentDropdown = By.xpath("//select[@id='payment-method']");
    private By bankName = By.xpath("//input[@id='bank_name']");
    private By accountName = By.xpath("//input[@id='account_name']");
    private By accountNumber = By.xpath("//input[@id='account_number']");
    private By confirmButton = By.xpath("//button[normalize-space()='Confirm']");

    public PaymentPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Select a payment method
    public PaymentPage selectPaymentMethod(String method) {
        Select dropdown = new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(paymentDropdown)));
        dropdown.selectByVisibleText(method);
        System.out.println(method + " selected");

        // If "Bank transfer" is selected, wait for the 3 fields to appear
        if (method.equalsIgnoreCase("Bank transfer")) {
            wait.until(ExpectedConditions.visibilityOfElementLocated(bankName));
            wait.until(ExpectedConditions.visibilityOfElementLocated(accountName));
            wait.until(ExpectedConditions.visibilityOfElementLocated(accountNumber));
            System.out.println("Bank transfer fields are now visible");
        }

        return this;
    }

    // Enter bank details (only if Bank Transfer is selected)
    public PaymentPage enterBankName(String name) {
        if (isBankTransferSelected()) {
            wait.until(ExpectedConditions.visibilityOfElementLocated(bankName)).sendKeys(name);
            System.out.println("Bank name entered: " + name);
        }
        return this;
    }

    public PaymentPage enterAccountName(String name) {
        if (isBankTransferSelected()) {
            wait.until(ExpectedConditions.visibilityOfElementLocated(accountName)).sendKeys(name);
            System.out.println("Account name entered: " + name);
        }
        return this;
    }

    public PaymentPage enterAccountNumber(String number) {
        if (isBankTransferSelected()) {
            wait.until(ExpectedConditions.visibilityOfElementLocated(accountNumber)).sendKeys(number);
            System.out.println("Account number entered: " + number);
        }
        return this;
    }

    // Click confirm button
    public OrderSuccessPage clickConfirm() {
        wait.until(ExpectedConditions.elementToBeClickable(confirmButton)).click();
        System.out.println("Confirm button clicked");
        return new OrderSuccessPage(driver);
    }

    // Helper to check if Bank Transfer is selected
    private boolean isBankTransferSelected() {
        Select dropdown = new Select(driver.findElement(paymentDropdown));1
        String selected = dropdown.getFirstSelectedOption().getText();
        return selected.equalsIgnoreCase("Bank transfer");
    }
}
*/
package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PaymentPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By paymentDropdown = By.id("payment-method"); // parent <select>
    private By bankName = By.id("bank_name");
    private By accountName = By.id("account_name");
    private By accountNumber = By.id("account_number");
    private By confirmButton = By.xpath("//button[normalize-space()='Confirm']");

    public PaymentPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Select payment method using Select class
    public PaymentPage selectPaymentMethod(String method) {
        Select dropdown = new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(paymentDropdown)));
        dropdown.selectByVisibleText(method); // or selectByValue("bank-transfer")
        System.out.println(method + " selected");

        // Wait for bank transfer fields to appear
        if (method.equalsIgnoreCase("Bank Transfer")) {
            wait.until(ExpectedConditions.visibilityOfElementLocated(bankName));
            wait.until(ExpectedConditions.visibilityOfElementLocated(accountName));
            wait.until(ExpectedConditions.visibilityOfElementLocated(accountNumber));
            System.out.println("Bank transfer fields are visible");
        }

        return this;
    }

    public PaymentPage enterBankName(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(bankName)).sendKeys(name);
        System.out.println("Bank name entered: " + name);
        return this;
    }

    public PaymentPage enterAccountName(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(accountName)).sendKeys(name);
        System.out.println("Account name entered: " + name);
        return this;
    }

    public PaymentPage enterAccountNumber(String number) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(accountNumber)).sendKeys(number);
        System.out.println("Account number entered: " + number);
        return this;
    }

    public OrderSuccessPage clickConfirm() {
        wait.until(ExpectedConditions.elementToBeClickable(confirmButton)).click();
        System.out.println("Confirm button clicked");
        return new OrderSuccessPage(driver);
    }
}
