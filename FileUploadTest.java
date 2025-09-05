package tests;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class FileUploadTest {
    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void uploadFile() {
        driver.get("https://demoqa.com/upload-download");
        WebElement upload = driver.findElement(By.id("uploadFile"));
        upload.sendKeys("C:\\Users\\Praveen\\Documents\\sample.txt"); // Update path
    }

    @AfterMethod
    public void teardown() {
        driver.quit();
    }
}