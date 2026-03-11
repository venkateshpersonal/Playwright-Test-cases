package Bulk_Testscripts_IFA;

import java.util.concurrent.TimeUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Lead_Create {

    @Test
    public void bulkCreateLeads() throws InterruptedException {
        WebDriverManager.firefoxdriver().setup();
        FirefoxDriver driver = new FirefoxDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

        driver.get("https://qa.ifaclick.com/login");
        driver.findElementById("email").sendKeys("venkatesh.prasad@techcanopy.com");
        driver.findElementById("password").sendKeys("Manuvenky7#");
        driver.findElementByXPath("//button[@type='submit']").click();
        driver.findElement(By.xpath("//span[text()='Leads']")).click();

        for (int i = 1450; i <= 1500; i++) {
            Thread.sleep(1500); // Wait before clicking Add Lead
            driver.findElement(By.xpath("//button[text()=' Add Lead']")).click();
            Thread.sleep(1500); // Wait for modal/form to load

            String name = "Automation Lead " + i;
            String email = "automationlead" + i + "@gmail.com";
            String phone = "9" + String.format("%09d", i); // e.g., 9100000100

            driver.findElement(By.id("name")).sendKeys(name);
            driver.findElement(By.id("email")).sendKeys(email);
            driver.findElement(By.id("phone")).sendKeys(phone);

            // Handle dropdown
            driver.switchTo().activeElement().sendKeys(Keys.TAB, Keys.ENTER);
            driver.switchTo().activeElement().sendKeys(Keys.ARROW_DOWN); 
            driver.switchTo().activeElement().sendKeys(Keys.ARROW_DOWN);
            driver.switchTo().activeElement().sendKeys(Keys.ENTER);

            driver.findElement(By.xpath("//button[@type='submit']")).click();
            Thread.sleep(3000); // Wait for lead to be created

            // Reset state by clicking on 'Leads' again
            driver.findElement(By.xpath("//span[text()='Leads']")).click();

            System.out.println("✅ Lead created: " + name + ", " + email + ", " + phone);
        }

        System.out.println("🎉 All leads created successfully.");
    }
}
