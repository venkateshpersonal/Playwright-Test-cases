package Playwright_Tests;

import java.nio.file.Path;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.SelectOption;
import com.microsoft.playwright.BrowserType.ConnectOptions;
import com.microsoft.playwright.BrowserType.ConnectOverCDPOptions;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.BrowserType.LaunchPersistentContextOptions;
import com.microsoft.playwright.Page;

public class AplaydropdownsSelectOptions {
	
	
	@Test
		
	public void main()
	{
		//Dropdowns using selectOptions()
			Playwright playwright=Playwright.create();
			
			Browser browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
			
			Page page = browser.newPage();
			
			page.navigate("https://www.globalsqa.com/demo-site/select-dropdown-menu/#google_vignette");
			//select by value or text 
			page.locator("select").selectOption("Australia");
			
			
			//selct by index 
			page.locator("select").selectOption(new SelectOption().setIndex(3));
			page.waitForTimeout(4000);
	}

}
