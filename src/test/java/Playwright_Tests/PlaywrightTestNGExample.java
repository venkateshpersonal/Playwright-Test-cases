package Playwright_Tests;

	
	import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.AssertJUnit;
	import com.microsoft.playwright.*;

import java.nio.file.Paths;

import org.testng.Assert;
	import org.testng.annotations.*;

	public class PlaywrightTestNGExample {

	    private Playwright playwright;
	    private Browser browser;
	    private Page page;

	    @BeforeClass
	    public void setup() {
	        // Initialize Playwright
	        playwright = Playwright.create();
	        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false)); // Set true for headless
	        page = browser.newPage();
	    }

	    @Test
	    public void testGoogleSearch() {
	        // Step 1: Navigate to Google
	        page.navigate("https://www.google.com");

	        // Step 2: Type 'Playwright Java' into the search box
	        page.fill("[name='q']", "Playwright Java");

	        // Step 3: Press Enter
	        page.keyboard().press("Enter");

	        // Step 4: Wait for results to load (Optional)
	        page.waitForTimeout(3000);

	        // Step 5: Capture the page title
	        String pageTitle = page.title();

	        // Step 6: Assert the page title contains 'Playwright'
	        AssertJUnit.assertTrue(pageTitle.contains("Playwright"));

	        // Step 7: Take a screenshot (optional)
	        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("google-search-result.png")));
	    }

	    @AfterMethod
		@AfterClass
	    public void tearDown() {
	        // Close the browser and clean up
	        browser.close();
	        playwright.close();
	    }
	}

	

