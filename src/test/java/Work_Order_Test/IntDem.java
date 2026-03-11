package Work_Order_Test;

import java.net.URI;

import javax.net.ssl.HttpsURLConnection;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class IntDem {

		// TODO Auto-generated method stub
		
//		I have a log entry from a server: String log = "Timestamp: 2024-01-20 | ErrorCode: 404 | Service: Payment";
//
//		Task: Write a Java function that:
//
//		Extracts the Error Code (404) as an Integer.
//
//		Extracts the Service Name (Payment).
//
//		Prints 'Critical Failure' ONLY IF the Error Code is greater than 400 AND Service is 'Payment'.
//
//		Constraint: Code must compile and run."
		
		
		@Test
		public void main()
		{
			
			WebDriverManager.firefoxdriver().setup();
			
			FirefoxDriver driver = new FirefoxDriver();
			
			
			driver.manage().window().maximize();
			
			driver.get("Timestamp: 2024-01-20 | ErrorCode: 404 | Service: Payment");
			
			WebElement allLinks = driver.findElementByTagName("a");
			
			for(WebElement x:allLinks)
				
			{
				
				String urls = x.getAttribute("href");
				
				
				
				URI links = new URI(urls);
				
				
				HttpsURLConnection httpConn=HttpsURLConnection.
				
			
			
			
		}
		
		
		
		

	}

}
