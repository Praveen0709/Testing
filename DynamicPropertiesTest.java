package tests;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class DynamicPropertiesTest {
    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void validateDynamicButton() {
        driver.get("https://demoqa.com/dynamic-properties");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement enableBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("enableAfter")));
        Assert.assertTrue(enableBtn.isEnabled());

        WebElement colorBtn = driver.findElement(By.id("colorChange"));
        String colorBefore = colorBtn.getCssValue("color");
        try { Thread.sleep(6000); } catch (InterruptedException e) {}
        String colorAfter = colorBtn.getCssValue("color");
        Assert.assertNotEquals(colorBefore, colorAfter);
    }

    @AfterMethod
    public void teardown() {
        driver.quit();
    }
}