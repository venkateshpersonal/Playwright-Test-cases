package Tests;

import org.testng.annotations.Test;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ScrollingScript {
	
	
	@Test
	public void main() throws InterruptedException
	
	{
//		WebDriverManager.firefoxdriver().setup();
//		
//		FirefoxDriver driver = new FirefoxDriver();
//		
//		driver.manage().window().maximize();
//		
//         driver.get("https://www.flipkart.com/");
//		
//		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
//		
//		
//		
//		driver.findElementByXPath("//input[@type='text']").sendKeys("men kurthas");		
//
//		driver.findElementByXPath("//button[@type='submit']").click();
//	
//		
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("window.scrollBy(0, 500);");
//		
		
		WebDriverManager.firefoxdriver().setup();
        FirefoxDriver driver = new FirefoxDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

        driver.get("https://qa.ifaclick.com/login");
        driver.findElementById("email").sendKeys("venkatesh.prasad@techcanopy.com");
        driver.findElementById("password").sendKeys("Manuvenky7#");
        driver.findElementByXPath("//button[@type='submit']").click();

        
        //to get cookies
        Set<Cookie> cookies = driver.manage().getCookies();
        System.out.println("cookies count: " + cookies.size());

        for (Cookie x : cookies) {
            System.out.println(x);
        }

        driver.quit();

		
		
	}

}
