package Work_Order_Test;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HttpURLCon2 {

		// TODO Auto-generated method stub
	
	
	@Test
	public void main() throws IOException
	{
		
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver();
		
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		driver.get("https://practice-automation.com/broken-links/");
		
		
		 List<WebElement> allLinks = driver.findElementsByTagName("a");
		
		 	
		
		for(WebElement x:allLinks)		
			
		{
			String allurl = x.getAttribute("href");
			
			if(allurl==null||allurl.isEmpty())
				
			{
				
				continue;
			}
					
			
			URL linkurl = new URL(allurl);
			
			
			HttpURLConnection httpcon=(HttpURLConnection) linkurl.openConnection();
			
			httpcon.setConnectTimeout(5000);
			httpcon.connect();
			
			int responseCode=httpcon.getResponseCode();
			
			if(responseCode>=400) {
				
				System.out.println("broken links:"+responseCode);
				

			}
			
			
			
			
			
			
			
			
		}

	}

}
