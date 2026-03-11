package Playwright_Tests;

	
	
	import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
	import com.microsoft.playwright.*;
	import org.testng.annotations.*;

	public class BookingFormListTest {

	    Playwright playwright;
	    Browser browser;
	    Page page;

	    @BeforeMethod
		@BeforeClass
	    public void setUp() {
	        playwright = Playwright.create();
	        browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false)); // Use .chromium() or .webkit() if needed
	        page = browser.newPage();
	    }

	    @Test
	    public void bookingFormList() throws InterruptedException {

	        page.navigate("https://booking-form-stg.eflag.in");

	        page.locator("#user_email").fill("project@eflag.ai");
	        page.locator("#user_password").fill("12345678");
	        page.locator("input[name='commit']").click();

	        // Click the button
	        page.locator("//button[@type='button']").click();

	        // Get the title and print it
	        String title = page.title();
	        System.out.println("Page Title: " + title);
	        Thread.sleep(2000);

	    }

	    @AfterMethod
		@AfterClass
	    public void tearDown() {
	        browser.close();
	        playwright.close();
	    }
	}



