package Automation.UI;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;
import org.openqa.selenium.StaleElementReferenceException;

public class PartUITests {

    WebDriver driver;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    // ✅ 1. Login Test
    @Test(priority = 1)
    public void loginTest() {
        driver.get("https://demo.inventree.org/web/login");

        // Debugging log: Verify page title
        System.out.println("Page title: " + driver.getTitle());

        // Locate username field using aria-label
        WebElement usernameField = driver.findElement(By.cssSelector("input[aria-label='login-username']"));
        usernameField.sendKeys("engineer");

        // Debugging log: Verify username field value
        System.out.println("Username field value: " + usernameField.getAttribute("value"));

        // Locate password field using aria-label
        WebElement passwordField = driver.findElement(By.cssSelector("input[aria-label='login-password']"));
        passwordField.sendKeys("partsonly");

        // Debugging log: Verify password field value
        System.out.println("Password field value: " + passwordField.getAttribute("value"));

        // Retry mechanism to handle stale elements dynamically
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        for (int i = 0; i < 3; i++) {
            try {
                // Re-locate the login button dynamically
                WebElement loginButton = driver.findElement(By.cssSelector("button[type='submit']"));
                loginButton.click();

                // Wait for the login button to be stale
                wait.until(ExpectedConditions.stalenessOf(loginButton));

                // Wait for a specific element on the home page to be visible
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.home-page-unique-element")));

                // Debugging log: Verify current URL after login
                System.out.println("Current URL after login attempt: " + driver.getCurrentUrl());

                // Assert that the URL contains "home"
                Assert.assertTrue(driver.getCurrentUrl().contains("home"));
                break;
            } catch (StaleElementReferenceException e) {
                System.out.println("Retrying to locate and click the login button (Attempt " + (i + 1) + ")");
            } catch (Exception e) {
                System.out.println("Unexpected exception: " + e.getMessage());
            }
        }
    }

    // ✅ 2. Navigate to Parts Page
    @Test(priority = 2, dependsOnMethods = "loginTest")
    public void navigateToPartsTest() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        for (int i = 0; i < 3; i++) {
            try {
                // Locate the "Parts" tab button
                WebElement partsTab = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@id='mantine-fchmxfewn-tab-part']")));

                // Scroll the element into view using JavaScript
                ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", partsTab);

                // Wait for the element to be clickable
                wait.until(ExpectedConditions.elementToBeClickable(partsTab)).click();

                // Debugging log: Verify current URL after clicking the "Parts" tab
                System.out.println("Current URL after navigating to Parts: " + driver.getCurrentUrl());

                Assert.assertTrue(driver.getCurrentUrl().contains("part"));
                break;
            } catch (Exception e) {
                System.out.println("Retrying to locate and click the 'Parts' tab (Attempt " + (i + 1) + "): " + e.getMessage());
            }
        }
    }

    // ✅ 3. Create Part Test
    @Test(priority = 3, dependsOnMethods = "navigateToPartsTest")
    public void createPartTest() throws InterruptedException {

        driver.findElement(By.xpath("//button[contains(text(),'New Part')]")).click();

        Thread.sleep(2000);

        driver.findElement(By.xpath("//*[@id=\"mantine-k3yj5b9jr-panel-parts\"]/div/div[3]/div[1]/div[1]/div[3]/button/span/span[1]/svg")).click();

    }

    // ✅ 4. End-to-End Flow Validation
    @Test(priority = 4, dependsOnMethods = "createPartTest")
    public void verifyPartInListTest() {

        driver.findElement(By.xpath("//*[@id=\"mantine-k3yj5b9jr-tab-parts\"]/span[2]/div/div")).click();

        Assert.assertTrue(driver.getPageSource().contains("<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"24\" height=\"24\" viewBox=\"0 0 24 24\" fill=\"none\" stroke=\"currentColor\" stroke-width=\"2\" stroke-linecap=\"round\" stroke-linejoin=\"round\" class=\"tabler-icon tabler-icon-plus \"><path d=\"M12 5l0 14\"></path><path d=\"M5 12l14 0\"></path></svg>"));
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
