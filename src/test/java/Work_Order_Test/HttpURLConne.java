package Work_Order_Test;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HttpURLConne {

	
	
	@Test
    public void main() throws InterruptedException, IOException
    {
		
		WebDriverManager.firefoxdriver().setup();
		WebDriver driver = new FirefoxDriver();
		
		
		driver.manage().window().maximize();
		
		driver.get("https://practice-automation.com/broken-links/");
		
		Thread.sleep(2000);
		
		List<WebElement> alllinks = driver.findElements(By.tagName("a"));
		
		int count = alllinks.size();
		System.out.println("count:"+count);
		
		
	    for(WebElement x:alllinks)
	    {
	    	
	    	String url = x.getAttribute("href");
	    	
	    	
	    	if(url==null||url.isEmpty())
	    	{
	    		
	    		continue;
	    	}
	    	
	    	
	    	URL linkUrl = new URL(url);
	    	
	    	
	    	
	    	HttpURLConnection httpCon=(HttpURLConnection) linkUrl.openConnection();
	    	
	    	
	    	
	    	httpCon.setConnectTimeout(5000);
	    	
	    	httpCon.connect();
	    	
	    	int responseCode = httpCon.getResponseCode();
	    	
	    	if(responseCode>=400)
	    	{
	    		
	    		System.out.println("Broken links:"+ url);
	    	}
	    	else {
	    		
	    		System.out.println("valid links:"+url);
	    	}
	    	
	    }
		
		
    }
}
