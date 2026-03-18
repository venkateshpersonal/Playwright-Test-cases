package Playwright_Tests;

import java.nio.file.Paths;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;


	
	
	
	
public class Aplay1 {
		
		
		@Test
				
		public void testpl1()

		{
			
			Playwright playwright = Playwright.create();
			
			Browser browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
			//Browser browser = playwright.firefox().launch();

			 Page page = browser.newPage();
			 
			 page.navigate("https://qa.ifaclick.com/login");
			 
			 page.locator("#email").fill("venkatesh.prasad@techcanopy.com");
			 
			 page.locator("#password").fill("Manuvenky7#");
			 
			 page.locator("//button[@type='submit']").click();
			 
			String currentUrl = page.url();
			
			page.waitForTimeout(4000);
			
			System.out.println("current url:"+currentUrl);
			
			String title = page.title();
			
			System.out.println("title page:"+title);
			
			page.screenshot(new Page.ScreenshotOptions()
					.setPath(Paths.get("loginpage.png")));
			
				
				

			}

		}


