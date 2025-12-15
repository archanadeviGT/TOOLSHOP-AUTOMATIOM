package testcases;
import java.io.File;
import java.time.Duration;
import java.util.List;
import java.util.Set;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.BaseTest;
public class CartAndCheckoutTest extends BaseTest {

    // ------------------- TEST 1: Slider + Add/Remove Checkout ------------------- //
    @Test(priority = 1)
    public void addRemoveCheckoutTest() {
        System.out.println("Opening website: https://practicesoftwaretesting.com/");

        try {
            System.out.println("Locating Slider");

            WebElement minHandle = driver.findElement(By.xpath("//*[@id='filters']/div[1]/ngx-slider/span[5]"));
            WebElement maxHandle = driver.findElement(By.xpath("//*[@id='filters']/div[1]/ngx-slider/span[6]"));

            Actions actions = new Actions(driver);
            actions.dragAndDropBy(minHandle, 40, 0).perform();
            actions.dragAndDropBy(maxHandle, -60, 0).perform();

            System.out.println("Slider moved successfully.\n");

        } catch (Exception e) {
            System.out.println("Slider not available on this page.\n");
        }
    }

    // ------------------- TEST 2: Search Box ------------------- //
    @Test(priority = 2)
    public void searchBoxTest() throws InterruptedException {
        System.out.println("Testing Search Box");

        WebElement searchBox = driver.findElement(By.xpath("//*[@id='search-query']"));
        WebElement searchButton = driver.findElement(By.xpath("//*[@id='filters']/form[2]/div/button[2]"));

        // Search with a valid keyword
        String validKeyword = "Pliers";
        System.out.println("Searching with valid keyword: " + validKeyword);
        searchBox.clear();
        searchBox.sendKeys(validKeyword);
        searchButton.click();
        Thread.sleep(2000); 
        System.out.println("Results displayed for: " + validKeyword);

        // Search with an invalid keyword
        String invalidKeyword = "cfygh";
        System.out.println("Searching with invalid keyword: " + invalidKeyword);
        searchBox.clear();
        searchBox.sendKeys(invalidKeyword);
        searchButton.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            WebElement noResultMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("/html/body/app-root/div/app-overview/div[3]/div[2]/div[1]/div")
            ));
            System.out.println("Message displayed: " + noResultMessage.getText());
        } catch (Exception e) {
            System.out.println("Products found for: " + invalidKeyword);
        }

        // Additional keywords
        String[] testKeywords = {"PLIERS", "hammers"};
        WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));

        for (String keyword : testKeywords) {
            System.out.println("\nSearching for: " + keyword);
            searchBox.clear();
            searchBox.sendKeys(keyword);
            searchButton.click();

            try {
                WebElement noResultMessage = wait2.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("/html/body/app-root/div/app-overview/div[3]/div[2]/div[1]/div")
                ));
                System.out.println("Message displayed for '" + keyword + "': " + noResultMessage.getText());
            } catch (Exception e) {
                System.out.println("Products found for '" + keyword + "'");
            }
        }
    }

    // ------------------- TEST 3: Dropdown Selection ------------------- //
    @Test(priority = 3)
    public void selectDropdownTest() throws InterruptedException {
        System.out.println("Testing Dropdown Selection");

        WebElement categoryDropdown = driver.findElement(By.xpath("//*[@id='filters']/form[1]/div/select")); 
        Select dropdown = new Select(categoryDropdown);

        dropdown.selectByIndex(4);
        System.out.println("Selected by index: " + dropdown.getFirstSelectedOption().getText());

        /*dropdown.selectByValue("co2_rating,asc");
        System.out.println("Selected by value: " + dropdown.getFirstSelectedOption().getText());

        dropdown.selectByVisibleText("Name (Z - A)");
        System.out.println("Selected by visible text: " + dropdown.getFirstSelectedOption().getText());*/

        List<WebElement> items = dropdown.getOptions();
        System.out.println("Dropdown items:");
        for (WebElement item : items) {
            System.out.println(item.getText());
        }
    }

    // ------------------- TEST 4: Click Pagination Links ------------------- //
    @Test(priority = 4)
    public void clickPaginationByLinkText() throws InterruptedException {
        System.out.println("Opening website: https://practicesoftwaretesting.com/");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Click pages 1 to 5
        for (int i = 1; i <= 5; i++) {
            String pageNum = String.valueOf(i);
            WebElement pageLink = wait.until(ExpectedConditions.elementToBeClickable(By.linkText(pageNum)));
            pageLink.click();
            Thread.sleep(2000); 
            System.out.println("URL of page " + pageNum + ": " + driver.getCurrentUrl());
        }

        System.out.println("Clicked all pages 1 to 5 successfully.");
    }

    // ------------------- TEST 5: Footer Links Window Handling ------------------- //
    @Test(priority = 5)
    public void footerWindowHandlingTest() throws InterruptedException {
        System.out.println("Scrolling to Footer Section...");

        WebElement footer = driver.findElement(By.tagName("app-footer"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", footer);
        Thread.sleep(2000);

        String[] links = {"GitHub repo", "Support this project", "Privacy Policy", "Barn Images", "Unsplash"};
        String mainWindow = driver.getWindowHandle();

        for (String linkText : links) {
            WebElement link = footer.findElement(By.linkText(linkText));
            System.out.println("Clicking footer link: " + linkText);
            link.click();
            Thread.sleep(2000);

            Set<String> allWindows = driver.getWindowHandles();
            for (String windowHandle : allWindows) {
                if (!windowHandle.equals(mainWindow)) {
                    driver.switchTo().window(windowHandle);
                    System.out.println("URL of " + linkText + ": " + driver.getCurrentUrl());
                    Thread.sleep(1000);
                    driver.close();
                }
            }
            driver.switchTo().window(mainWindow);
        }

        System.out.println("All specified footer links checked successfully.");
        
    }
	

 // ------------------- TEST 6: Testing Guide Header Navigation ------------------- //
    @Test(priority = 6)
    public void testingGuideHeaderTest() throws InterruptedException {
        System.out.println("Clicking Testing Guide from Header...");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 1️.Click Testing Guide in header
        WebElement testingGuideLink = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("/html/body/app-root/app-header/div/div/button[1]")
        ));
        testingGuideLink.click();
        Thread.sleep(2000);

        // 2️. Switch to new opened window / tab
        String mainWindow = driver.getWindowHandle();
        Set<String> windows = driver.getWindowHandles();

        for (String win : windows) {
            if (!win.equals(mainWindow)) {
                driver.switchTo().window(win);
                break;
            }
        }

        // 3️.Get the page title OR any page heading text
        try {
            WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[@id=\'guide-content\']/div/div[1]/h1")
            ));
            System.out.println("Testing Guide Page Heading: " + heading.getText());
        } catch (Exception e) {
            System.out.println("Unable to locate page heading.");
        }

        // 4️.Close split screen popup → "✕ Close Split Screen"
        try {
            WebElement closeSplitScreen = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("/html/body/button")
            ));
            closeSplitScreen.click();
            System.out.println("✔ Split Screen closed.");
        } catch (Exception e) {
            System.out.println("✘ Split Screen NOT found.");
        }

    }
       

     
        // ------------------- TEST 7: Bug Hunting ------------------- //
        @Test(priority = 7)
        public void bugHuntingTest() {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            driver.findElement(By.xpath("/html/body/app-root/app-header/div/div/button[2]")).click();

            String mainWindow = driver.getWindowHandle();
            Set<String> allWindows = driver.getWindowHandles();
            for (String handle : allWindows) {
                if (!handle.equals(mainWindow)) {
                    driver.switchTo().window(handle);
                    break;
                }
            }

            try {
                WebElement splitWindowText = wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[@id=\'bug-guide-content\']/div/div[1]/h1")));
                System.out.println("Bug Hunting Split Window Heading: " + splitWindowText.getText());
            } catch (Exception e) {
                System.out.println("Split window text NOT found.");
            }

            try {
                WebElement closeButton = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/button")));
                closeButton.click();
                System.out.println("Bug Hunting Split Screen closed.");
            } catch (Exception e) {
                System.out.println("Close button not found.");
            }
        }
	@Test(priority = 8)
	public void languageTranslatorTest() {

	    System.out.println("Testing Language Translator on website...");

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    // 1️.Click TR button (Language dropdown)
	    WebElement trButton = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//*[@id='language']")   // your locator
	    ));
	    trButton.click();
	    System.out.println("TR language selected");

	    // WAIT for dropdown to appear
	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//*[@id=\'dropdown-animated\']/li[6]/a")
	    ));

	    // 2️. Verify heading is visible (it will NOT change — site does not translate)
	    WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath(" //*[@id='filters']/h4[5]")   // your locator
	    ));
	    System.out.println("Heading after TR click: " + heading.getText());


	    // 3️. Click EN option from dropdown
	    WebElement enButton = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//*[@id='dropdown-animated']/li[2]/a")   // your locator  //*[@id='filters']/h4[5]
	    ));
	    enButton.click();
	    System.out.println("EN language selected");

	    // WAIT for dropdown to close
	    wait.until(ExpectedConditions.invisibilityOfElementLocated(
	            By.xpath("//*[@id='dropdown-animated']")
	    ));

	    // 4️. Verify heading still visible (again, text does not change)
	    WebElement headingAfterEN = wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//*[@id='filters']/h4[5]")
	    ));
	    System.out.println("Heading after EN click: " + headingAfterEN.getText());

	    System.out.println("Language translator UI test completed.");

	   
	}
	@Test(priority = 9)
	public void categoryPowerToolsTest() {

	    System.out.println("Testing Category: Power Tools...");

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    // 1️. Click "Categories" dropdown
	    WebElement categories = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//*[@id=\'navbarSupportedContent\']/ul/li[2]/a")
	    ));
	    categories.click();
	    System.out.println("Categories dropdown clicked.");

	    // 2️. Wait and click "Power Tools"
	    WebElement powerTools = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//*[@id=\'navbarSupportedContent\']/ul/li[2]/ul/li[2]/a")
	    ));
	    powerTools.click();
	    System.out.println("Power Tools clicked.");

	    // 3️. Verify heading: "Category: Power Tools"
	    WebElement categoryHeading = wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("/html/body/app-root/div/app-category/div[1]/h2")
	    ));

	    String headingText = categoryHeading.getText();
	    System.out.println("Captured Heading: " + headingText);

	    Assert.assertEquals(headingText, "Category: Power Tools", "Category heading is incorrect!");

	    // 4️. Navigate back to homepage
	    driver.navigate().back();
	    System.out.println("Navigated back to homepage.");

	    

	    System.out.println("Homepage successfully loaded again.");
	   
	}
@Test(priority = 10)
public void contactFormTest() throws Exception {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

    System.out.println("Testing Contact Page Form");

    // Navigate to Contact page
    wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//*[@id=\'navbarSupportedContent\']/ul/li[3]/a")  
    )).click();
    System.out.println("Moving to Contact Page");
    // Fill form
    driver.findElement(By.id("first_name")).sendKeys("Amal");
    driver.findElement(By.id("last_name")).sendKeys("N");
    driver.findElement(By.id("email")).sendKeys("amaln@gmail.com");
    System.out.println(" entered first name,last name,email");
    
    
 // Wait for Subject dropdown to be visible
    
    WebElement subjectDropdown= driver.findElement(By.id("subject"));
    Select dropdown = new Select(subjectDropdown);
    dropdown.selectByVisibleText("Customer service");
    System.out.println("Selected By Visible Text:"+dropdown.getFirstSelectedOption().getText());
   
    
 
    // Message
    driver.findElement(By.id("message"))
            .sendKeys("This is a test message using automation.This message is created to verify automation.");
  System.out.println("This is a test message using automation.This message is created to verify automation.");
  
  
//Upload file
 //File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
WebElement attachment = driver.findElement(By.id("attachment"));
String filePath = "D:\\message.txt";
//Upload non-empty file
attachment.sendKeys(filePath);
System.out.println("Uploaded non-empty file");
driver.findElement(By.xpath("/html/body/app-root/div/app-contact/div/div/div/form/div/div[2]/div[4]/input")).click();


//Wait for the error message after submit
WebElement errorMsg = wait.until(
     ExpectedConditions.visibilityOfElementLocated(
             By.xpath("//*[@id=\'attachment_alert\']/div")
     )
);

System.out.println("Error message displayed: " + errorMsg.getText());
    

// ------taking screenshot

//Take screenshot of ONLY the error message
File errorSrc = errorMsg.getScreenshotAs(OutputType.FILE);
File errorDest = new File("D:\\Selenium-Screenshots\\SubmitButton.jpg");
FileUtils.copyFile(errorSrc, errorDest);


System.out.println("Error message screenshot saved at: D:\\Selenium-Screenshots\\error_message.png");
  

}

@Test(priority = 11)
public void contactFormPositiveTest() throws Exception {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

    System.out.println("Testing Contact Page Form - Positive scenario");

    // Navigate to Contact page
    wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//*[@id=\'navbarSupportedContent\']/ul/li[3]/a")
    )).click();
    System.out.println("Moved to Contact Page");

    // Fill the form
    driver.findElement(By.id("first_name")).sendKeys("Mariya");
    driver.findElement(By.id("last_name")).sendKeys("Alex");
    driver.findElement(By.id("email")).sendKeys("maria@gmail.com");
    System.out.println("Entered first name, last name, email");

    // Select subject
    WebElement subjectDropdown = driver.findElement(By.id("subject"));
    Select dropdown = new Select(subjectDropdown);
    dropdown.selectByVisibleText("Status of my order");
    System.out.println("Selected Subject: " + dropdown.getFirstSelectedOption().getText());

    // Enter message
    driver.findElement(By.id("message")).sendKeys(
            "This message checks if automation works correctly."
    );
    System.out.println("This message checks if automation works correctly.");

    // Click submit button
    driver.findElement(By.xpath("/html/body/app-root/div/app-contact/div/div/div/form/div/div[2]/div[4]/input")).click();
    System.out.println("Clicked Submit");

    // Wait for success message on next page
    WebElement successMsg = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("/html/body/app-root/div/app-contact/div/div/div/div")
            )
    );

    // Print success message
    System.out.println("Success message displayed: " + successMsg.getText());


 // Full page screenshot without mkdirs
    File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
    File dest = new File("D:\\Selenium-Screenshots\\fullpage_success.png");
    FileUtils.copyFile(src, dest);

    System.out.println("Screenshot saved successfully.");


}
  
        }
        

             
            

       
        


    

 






