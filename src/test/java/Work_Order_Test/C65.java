
package Work_Order_Test;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class C65 {

	
	
	@Test
	public void main()
	{
		
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		
		WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(10));
		
       driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS)	;
       
       driver.get("https://qa.ifaclick.com/login");
       
       driver.findElementById("email").sendKeys("venkatesh.prasad@techcanopy.com");
       
       driver.findElementById("password").sendKeys("Manuvenky7#");
       
       driver.findElementByXPath("//button[@type='submit']").click();
       
      String Acturl = driver.getCurrentUrl();
      
      System.out.println(Acturl);
      
      String Exurl="random url";
      
      //number of leads
      
     String leadCount = driver.findElementByXPath("(//div[text()='Lead'])[1]/following::div[2]").getText();
     
     System.out.println("No of leads:"+leadCount);
      
		
	}
}
