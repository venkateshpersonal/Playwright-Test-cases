package ifa;


	
	
	
	

	import java.util.concurrent.TimeUnit;
	import java.util.List;

	import org.openqa.selenium.By;
	import org.openqa.selenium.JavascriptExecutor;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.Test;

	import io.github.bonigarcia.wdm.WebDriverManager;

	public class IfaTC67 {

	    @Test
	    public void Recently_added_leads() throws InterruptedException {

	        WebDriverManager.firefoxdriver().setup();
	        
	       FirefoxOptions opt = new FirefoxOptions();
	        opt.setHeadless(true);
	        
	        
	        FirefoxDriver driver = new FirefoxDriver(opt);


	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

	        driver.get("https://qa.ifaclick.com/login");
	        driver.findElementById("email").sendKeys("venkatesh.prasad@techcanopy.com");
	        driver.findElementById("password").sendKeys("Manuvenky7#");
	        driver.findElementByXPath("//button[@type='submit']").click();

	        Thread.sleep(4000); // 
	        
	        
	        
	        //Recently_added_leads

	        //  Find all "View All" buttons
	        List<WebElement> buttons = driver.findElements(By.xpath("//button[text()='View All']"));
	        System.out.println("Number of 'View All' buttons found: " + buttons.size());

	        if (buttons.size() >= 3) 
	        {
	            WebElement target = buttons.get(2); // 3rd button (index 2)

	            //  Scroll into view
	            JavascriptExecutor js = (JavascriptExecutor) driver;
	            js.executeScript("arguments[0].scrollIntoView({block: 'center'});", target);
	            Thread.sleep(1000);

	            //  Click using JavaScript
	            js.executeScript("arguments[0].click();", target);
	            System.out.println(" Successfully clicked the 3rd 'View All' button!");
	        } else {
	            System.out.println("⚠ Less than 3 'View All' buttons found.");
	        }

	        Thread.sleep(3000);
	        driver.close();
	        
	        
	        
	        
	    }
	}


