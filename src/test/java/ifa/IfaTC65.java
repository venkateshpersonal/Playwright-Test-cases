package ifa;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class IfaTC65 {
	
	
	@Test
    public void main() throws InterruptedException {

        WebDriverManager.firefoxdriver().setup();
        FirefoxDriver driver = new FirefoxDriver();

        driver.manage().window().maximize();
        driver.get("https://qa.ifaclick.com/login");

        driver.findElement(By.id("email")).sendKeys("venkatesh.prasad@techcanopy.com");
        driver.findElement(By.id("password")).sendKeys("Manuvenky7#");
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'Recently Added Leads')]")));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 1000);");  // scroll down 1000px

    List<WebElement> allLinks = driver.findElementsByTagName("a") ;    
    
    
    int count = allLinks.size();
    
    
    System.out.println(count);
    
    for(WebElement links: allLinks)
    	
    {
    	
    	String text = links.getText();
        System.out.println(text);

    }
    
        
        Thread.sleep(3000);
        driver.quit();
        
        
        
        
    }
}
