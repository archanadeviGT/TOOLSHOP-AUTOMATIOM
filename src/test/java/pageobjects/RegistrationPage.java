/*package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class RegistrationPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By firstName = By.xpath("//input[@id='first_name']");
    private By lastName = By.xpath("//input[@id='last_name']");
    private By dob = By.xpath("//input[@id='dob']");
    private By street = By.xpath("//input[@id='street']");
    private By postalCode = By.xpath("//input[@id='postal_code']");
    private By city = By.xpath("//input[@id='city']");
    private By state = By.xpath("//input[@id='state']");
    private By country = By.xpath("//select[@id='country']");
    private By phone = By.xpath("//input[@id='phone']");
    private By email = By.xpath("//input[@id='email']");
    private By password = By.xpath("//input[@id='password']");
    private By registerButton = By.xpath("//button[@type='submit']");

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Method chaining for all input fields
    public RegistrationPage enterFirstName(String fname) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName)).sendKeys(fname);
        return this;
    }

    public RegistrationPage enterLastName(String lname) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(lastName)).sendKeys(lname);
        return this;
    }

    public RegistrationPage enterDOB(String birthDate) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(dob)).sendKeys(birthDate);
        return this;
    }

    public RegistrationPage enterStreet(String streetName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(street)).sendKeys(streetName);
        return this;
    }

    public RegistrationPage enterPostalCode(String code) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(postalCode)).sendKeys(code);
        return this;
    }

    public RegistrationPage enterCity(String cityName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(city)).sendKeys(cityName);
        return this;
    }

    public RegistrationPage enterState(String stateName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(state)).sendKeys(stateName);
        return this;
    }

    public RegistrationPage enterCountry(String countryName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(country)).sendKeys(countryName);
        return this;
    }

    public RegistrationPage enterPhone(String phoneNumber) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(phone)).sendKeys(phoneNumber);
        return this;
    }

    public RegistrationPage enterEmail(String emailAddr) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(email)).sendKeys(emailAddr);
        return this;
    }

    public RegistrationPage enterPassword(String pwd) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(password)).sendKeys(pwd);
        return this;
    }

    public RegistrationPage clickRegister() {
        wait.until(ExpectedConditions.elementToBeClickable(registerButton)).click();
        System.out.println("Register button clicked");
        return this;
    }

 // Get main banner error (like "Registration failed")
    public String getErrorBannerMessage() {
        try {
            WebElement banner = driver.findElement(errorBanner);
            return banner.getText().trim();
        } catch (Exception e) {
            return ""; // No banner present
        }
    }

    // Get all field-specific error messages
    public List<String> getAllFieldErrors() {
        List<String> errors = new ArrayList<>();
        try {
            List<WebElement> errorElements = driver.findElements(fieldErrors);
            for (WebElement e : errorElements) {
                String text = e.getText().trim();
                if (!text.isEmpty()) {
                    errors.add(text);
                }
            }
        } catch (Exception e) {
            // No errors found
        }
        return errors;
}
*/
package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class RegistrationPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Input fields
    private By firstName = By.xpath("//input[@id='first_name']");
    private By lastName = By.xpath("//input[@id='last_name']");
    private By dob = By.xpath("//input[@id='dob']");
    private By street = By.xpath("//input[@id='street']");
    private By postalCode = By.xpath("//input[@id='postal_code']");
    private By city = By.xpath("//input[@id='city']");
    private By state = By.xpath("//input[@id='state']");
    private By country = By.xpath("//select[@id='country']");
    private By phone = By.xpath("//input[@id='phone']");
    private By email = By.xpath("//input[@id='email']");
    private By password = By.xpath("//input[@id='password']");
    private By registerButton = By.xpath("//button[@type='submit']");

    // **Error locators must be declared here**
    private By errorBanner = By.cssSelector(".alert.alert-danger"); // main error banner
    private By fieldErrors = By.cssSelector(".invalid-feedback, .text-danger, .error"); // field-specific errors

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Input methods
    public RegistrationPage enterFirstName(String fname) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName)).sendKeys(fname);
        return this;
    }

    public RegistrationPage enterLastName(String lname) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(lastName)).sendKeys(lname);
        return this;
    }

    public RegistrationPage enterDOB(String birthDate) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(dob)).sendKeys(birthDate);
        return this;
    }

    public RegistrationPage enterStreet(String streetName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(street)).sendKeys(streetName);
        return this;
    }

    public RegistrationPage enterPostalCode(String code) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(postalCode)).sendKeys(code);
        return this;
    }

    public RegistrationPage enterCity(String cityName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(city)).sendKeys(cityName);
        return this;
    }

    public RegistrationPage enterState(String stateName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(state)).sendKeys(stateName);
        return this;
    }

    public RegistrationPage enterCountry(String countryName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(country)).sendKeys(countryName);
        return this;
    }

    public RegistrationPage enterPhone(String phoneNumber) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(phone)).sendKeys(phoneNumber);
        return this;
    }

    public RegistrationPage enterEmail(String emailAddr) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(email)).sendKeys(emailAddr);
        return this;
    }

    public RegistrationPage enterPassword(String pwd) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(password)).sendKeys(pwd);
        return this;
    }

    public RegistrationPage clickRegister() {
        wait.until(ExpectedConditions.elementToBeClickable(registerButton)).click();
        return this;
    }

    // Error message methods
    public String getErrorBannerMessage() {
        try {
            WebElement banner = wait.until(ExpectedConditions.visibilityOfElementLocated(errorBanner));
            return banner.getText().trim();
        } catch (Exception e) {
            return ""; // no banner
        }
    }

    public List<String> getAllFieldErrors() {
        List<String> errors = new ArrayList<>();
        try {
            List<WebElement> errorElements = driver.findElements(fieldErrors);
            for (WebElement e : errorElements) {
                String text = e.getText().trim();
                if (!text.isEmpty()) {
                    errors.add(text);
                }
            }
        } catch (Exception e) {
            // no field errors
        }
        return errors;
    }

    // Helper methods
    public String getPageTitle() {
        return driver.getTitle();
    }

    public String getCurrentURL() {
        return driver.getCurrentUrl();
    }
 // Add a locator specifically for phone field error
    private By phoneError = By.xpath("/html/body/app-root/div/app-register/div/div/div/form/div/div[9]/div/div"); 
    // Adjust XPath according to your website's actual error message element

    // Add getter method for phone error
    public String getPhoneErrorMessage() {
        try {
            WebElement errorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(phoneError));
            return errorElement.getText().trim();
        } catch (Exception e) {
            return ""; // No error message displayed
        }
    }

}
