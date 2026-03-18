package Playwright_Tests;

import java.awt.Dialog;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class AplayAlertPopupOnDialog {
	
	
	@Test
	public void main()
	{
		
		Playwright playwright=Playwright.create();
		
		Browser browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
		
		Page page = browser.newPage();
		
		
		page.navigate("https://demo.automationtesting.in/Alerts.html");
		
		//hadking alert we should use page.onDialogue -> --lammda function which is used to handle events
		
		page.onDialog(dialog ->{
			
			
			dialog.accept();
		});

		page.locator("//button[@class='btn btn-danger']").click();

		page.waitForTimeout(3000);
		
		
		
	}

}
