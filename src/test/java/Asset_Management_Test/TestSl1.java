package Asset_Management_Test;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.util.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestSl1 {

	
		
		@Test
		public void main() throws InterruptedException
		{
			
			
			WebDriverManager.firefoxdriver().setup();
			
			FirefoxDriver driver = new FirefoxDriver();
			
			driver.manage().window().maximize();
			
			driver.get("https://www.flipkart.com");
			
			
			String actualTitle = driver.getTitle();
			
			//System.out.println(actualTitle);
			
			String expectedTitle="Online Shopping Site for Mobiles, Electronics, Furniture, Grocery, Lifestyle, Books & More. Best Offers!";
			
			
			//hard assert stops the execution when assertion fails(for blocker and critical issues)
			//org.testng.Assert.assertEquals(actualTitle, expectedTitle, "login passed" );
			
			SoftAssert sft = new SoftAssert();
			
			//Soft assert- Doesn't stop the execution if assertion fails-(for minor issues, collects all the issues and shows at last)
			
			sft.assertEquals(actualTitle, expectedTitle, "login passed");
			
			
			//String expectedTitle
			
			
			System.out.println("Done");
			Thread.sleep(3000);
			
		}

	}


