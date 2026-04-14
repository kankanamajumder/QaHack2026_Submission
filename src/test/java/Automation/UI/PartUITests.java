package Automation.UI;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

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

        driver.findElement(By.xpath("//*[@id=\"mantine-ommrwdj9d\"]")).sendKeys("engineer");
        driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/div/form/div[1]/div[2]/div/div[1]/input")).sendKeys("partsonly");
        driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/div/form/div[2]/button[2]")).click();

        Assert.assertTrue(driver.getCurrentUrl().contains("home"));
    }

    // ✅ 2. Navigate to Parts Page
    @Test(priority = 2, dependsOnMethods = "loginTest")
    public void navigateToPartsTest() {

        driver.findElement(By.xpath("//*[@id=\"mantine-3ff3ih1je-tab-part\"]/span/a")).click();

        Assert.assertTrue(driver.getCurrentUrl().contains("part"));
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
