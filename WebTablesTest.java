package tests;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class WebTablesTest {
    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void addAndDeleteRow() {
        driver.get("https://demoqa.com/webtables");
        driver.findElement(By.id("addNewRecordButton")).click();
        driver.findElement(By.id("firstName")).sendKeys("Praveen");
        driver.findElement(By.id("lastName")).sendKeys("Kumar");
        driver.findElement(By.id("userEmail")).sendKeys("praveen@example.com");
        driver.findElement(By.id("age")).sendKeys("30");
        driver.findElement(By.id("salary")).sendKeys("50000");
        driver.findElement(By.id("department")).sendKeys("QA");
        driver.findElement(By.id("submit")).click();

        driver.findElement(By.xpath("//div[text()='Praveen']/ancestor::div[@class='rt-tr-group']//span[@title='Delete']")).click();
    }

    @AfterMethod
    public void teardown() {
        driver.quit();
    }
}