package ifa;

import org.testng.annotations.Test;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class IfabulkCreatLead {

    // Phone number generator
    public String generatePhoneNumber() {
        long number = 7000000000L + (long)(Math.random() * 1000000000L);
        return String.valueOf(number);
    }

    @Test(invocationCount = 0)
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

        for (int i = 1801; i <= 1900; i++) {
            driver.findElement(By.xpath("//button[text()=' Add Lead']")).click();
            Thread.sleep(1000);

            String name = "Lead " + i;
            String email = "lead" + i + "@gmail.com";
            String phone = generatePhoneNumber();

            driver.findElement(By.id("name")).sendKeys(name);
            driver.findElement(By.id("email")).sendKeys(email);
            driver.findElement(By.id("phone")).sendKeys(phone);
            driver.switchTo().activeElement().sendKeys(Keys.TAB, Keys.ENTER);
            driver.switchTo().activeElement().sendKeys(Keys.ARROW_DOWN);
            driver.switchTo().activeElement().sendKeys(Keys.ARROW_DOWN);
            driver.switchTo().activeElement().sendKeys(Keys.ENTER);

            driver.findElement(By.xpath("//button[@type='submit']")).click();
            Thread.sleep(2000);
        }
    }
}
