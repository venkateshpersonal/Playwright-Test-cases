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

public class C54 {
	
	@Test
	public void main() throws IOException
	{
		
		WebDriverManager.firefoxdriver().setup();
		
		FirefoxDriver driver = new FirefoxDriver();
		
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		driver.get("https://practice-automation.com/broken-links/");
		
		 List<WebElement> alllinks = driver.findElementsByTagName("a");
		
		
		for(WebElement x: alllinks)
			
		{
			
			String allUrl = x.getAttribute("href");
			
			if(allUrl==null||allUrl.isEmpty())
				
			{
				
				continue;
			}
			
		URL linkurl = new URL(allUrl);
		
		HttpURLConnection httpcon=(HttpURLConnection ) linkurl.openConnection();
		
		httpcon.setConnectTimeout(5000);
		
		httpcon.connect();
		
		int rescode = httpcon.getResponseCode();
		URL brokenurl = httpcon.getURL();
		if(rescode>=400)
		{
			System.out.println("broken links:"+rescode);
			
			System.out.println(brokenurl);
		}
		
		
		}
	}

}
