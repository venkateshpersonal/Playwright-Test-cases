package Org_Registration_Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class RegisterOrganizationTest {

    WebDriver driver;
    WebDriverWait wait;

    // You can also move these to a config/properties file if needed
    private final String email = "automationtestdesign@gmail.com";       // Your Gmail here
    private final String appPassword = "rqih uaqm xxrm lnxs";            // Your Gmail app password here

    @BeforeClass
    public void setup() {
        driver = new FirefoxDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(90));
        driver.manage().window().maximize();
    }

    @Test
    public void testOtpVerification() {
        try {
        	driver.get("https://qa.ifaclick.com/");
    		

    		driver.findElement(By.xpath("//button[text()='Register']")).click();
    		
    		driver.manage().window().maximize();
    		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
    		
    		
    		
    		driver.findElement(By.id("firstName")).sendKeys("New 1");
    		
    		driver.findElement(By.id("lastName")).sendKeys("Auto Organization");
    		
    		
    		
    		driver.findElement(By.id("email")).sendKeys("automationtestdesign@gmail.com");
    		
    		
    		
    		driver.findElement(By.id("orgName")).sendKeys("new1_Auto_Organization");
    		
    		driver.findElement(By.xpath("//button[text()='Create Account']")).click();

    		
    		driver.findElement(By.xpath("//button[text()='I Agree']")).click();

            // Step 3: Wait for OTP email to arrive
            Thread.sleep(10000); // Wait 10 seconds — can be optimized later

            // Step 4: Fetch OTP from Gmail
            String otp = GmailOTPReader.fetchOtpFromGmail(email, appPassword);
            System.out.println("Fetched OTP: " + otp);

            // Step 5: Enter OTP in UI
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("code")));
            driver.findElement(By.id("code")).sendKeys(otp);
            driver.findElement(By.id("verifyBtn")).click();
            driver.findElement(By.xpath("//button[@type='submit']")).click();

            // Step 6: Validate verification success
            WebElement body = wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
            Assert.assertTrue(body.getText().contains("Organization verified"), "OTP verification failed!");

        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
