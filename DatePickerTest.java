package tests;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class DatePickerTest {
    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void selectDate() {
        driver.get("https://demoqa.com/date-picker");
        WebElement dateInput = driver.findElement(By.id("datePickerMonthYearInput"));
        dateInput.clear();
        dateInput.sendKeys("09/10/2025");
        dateInput.sendKeys(Keys.ENTER);
    }

    @AfterMethod
    public void teardown() {
        driver.quit();
    }
}