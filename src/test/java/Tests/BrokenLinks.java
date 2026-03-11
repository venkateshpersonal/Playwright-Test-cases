package Tests;

import org.testng.annotations.Test;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.List;

import javax.net.ssl.HttpsURLConnection;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;



public class BrokenLinks {
	@Test
	public void main() throws IOException
	{
     	WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver();

		driver.manage().window().maximize();

		driver.get("https://practice-automation.com/broken-links/");
      	List<WebElement> allLinks = driver.findElements(By.tagName("a"));  //a --because all the links will be in a tag

        for(WebElement x:allLinks)

		{
         	String url = x.getAttribute("href");  //href--all the urls will be in href attribute

            // Step 3: Skip invalid links
			if(url==null||url.isEmpty())
			{
				continue;
			}

			// Step 4: Create URL object
			URL linkUrl = new URL(url);

			// Step 5: Open HTTP connection(HttpURLConnection is a Java class used to communicate with a web server using the HTTP protocol and get the server’s response (status code).)

			HttpsURLConnection httpcon=(HttpsURLConnection) linkUrl.openConnection();

			httpcon.setConnectTimeout(5000);

			httpcon.connect();

			// Step 6: Get response code
        	int responseCode = httpcon.getResponseCode();

			if(responseCode>=400)
			{
            	System.out.println("broken links:"+ url);
			}
			else {

				System.out.println("valid links:"+url);
			}
		}}}

		
	


