package tests;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class CheckBoxTest {
    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void clickClassifiedCheckbox() {
        driver.get("https://demoqa.com/checkbox");
        driver.findElement(By.cssSelector("button[title='Toggle']")).click();
        driver.findElement(By.xpath("//span[text()='Documents']/preceding-sibling::button")).click();
        driver.findElement(By.xpath("//span[text()='Office']/preceding-sibling::button")).click();
        driver.findElement(By.xpath("//span[text()='Classified']")).click();
    }

    @AfterMethod
    public void teardown() {
        driver.quit();
    }
}