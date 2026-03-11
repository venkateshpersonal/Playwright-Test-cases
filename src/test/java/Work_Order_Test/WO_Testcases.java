package Work_Order_Test;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Keys;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WO_Testcases {
	
	
	@Test(groups = {"Smoke"})
	public void Work_order_list() throws InterruptedException
	{
		WebDriverManager.firefoxdriver().setup();
		
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
		
         driver.get("https://wow-stg.eflag.in/");
		
		driver.findElementById("user_email").sendKeys("project@eflag.ai");
		driver.findElementById("user_password").sendKeys("12345678");
		driver.findElementByName("commit").click();
		
		//list of all work orders
		
		
		
		driver.findElementByXPath("//a[@class='MuiListItem-root MuiListItem-gutters MuiListItem-padding css-lul6hs']//div[@class='MuiListItemIcon-root css-1d8x8d7']//*[name()='svg']//*[name()='path' and contains(@d,'M14 2H6c-1')]").click();
	     
		
//		TakesScreenshot ts = (TakesScreenshot)driver;
//		 try {
//			Thread.sleep(5000);
//		} catch (InterruptedException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		 
//		 File Src = ts.getScreenshotAs(OutputType.FILE);
//		 
//		 File dst = new File("Screenshot.png");
//		 
//		 try {
//		 FileHandler.copy(Src, dst);
//		 }
//		 catch (Exception e) {
//			// TODO: handle exception
//			 
//			 e.printStackTrace();
//		
		
		Thread.sleep(4000);
		driver.close();
	
	
	}
	
	@Test(groups = {"Sanity"})
	public void Create_workorder() throws InterruptedException
	{
		WebDriverManager.firefoxdriver().setup();
		
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
		
         driver.get("https://wow-stg.eflag.in/");
		
		driver.findElementById("user_email").sendKeys("project@eflag.ai");
		driver.findElementById("user_password").sendKeys("12345678");
		driver.findElementByName("commit").click();
		
		
		
		//To create the work order for Delhi location
		
		driver.findElementByXPath("//button[normalize-space()='Add Work Order']").click();
		
		driver.switchTo().activeElement().sendKeys(Keys.TAB, Keys.ARROW_DOWN, "delhi", Keys.ARROW_DOWN,Keys.ENTER);
		
		
		driver.findElementByXPath("//button[@type='button' and @tabindex='0' and @class='MuiButtonBase-root MuiButton-root MuiButton-text MuiButton-textPrimary MuiButton-sizeMedium MuiButton-textSizeMedium MuiButton-colorPrimary MuiButton-root MuiButton-text MuiButton-textPrimary MuiButton-sizeMedium MuiButton-textSizeMedium MuiButton-colorPrimary css-iyey26' and text()='Yes'] ").click();
		
		Thread.sleep(2000);
		driver.close();
		
	}
	
	@Test(groups = {"Sanity"})
	public void Role_master_creation() throws InterruptedException
	{
		WebDriverManager.firefoxdriver().setup();
		
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
		
         driver.get("https://wow-stg.eflag.in/");
		
		driver.findElementById("user_email").sendKeys("project@eflag.ai");
		driver.findElementById("user_password").sendKeys("12345678");
		driver.findElementByName("commit").click();
		
		driver.findElementByXPath("//a[@href='/master-management']//div[@class='MuiListItemIcon-root css-1d8x8d7']//*[name()='svg']").click();
		
		
		//Role master creation
		
		
		driver.findElementByXPath("//a[@href='/master-management/role_master']//div[@class='MuiPaper-root MuiPaper-elevation MuiPaper-rounded MuiPaper-elevation3 MuiCard-root card css-14rmpk9']//div[@class='MuiCardContent-root card-content css-15q2cw4']//div[@class='MuiBox-root css-1nk2ei3']").click();
	
	    //driver.findElementByTagName("//button[text()='Add New Data']").click();
		
		driver.findElementByXPath("//button[normalize-space()='Add New Data' and text()='Add New Data']").click();
		
		driver.switchTo().activeElement().sendKeys(Keys.TAB, "QA sample test", Keys.TAB);
		
		Actions actions = new Actions(driver);
		actions.sendKeys(Keys.TAB).pause(Duration.ofSeconds(1)) // Pause to ensure field is ready
		.sendKeys("01/01/2020")  // Type the date
		.sendKeys(Keys.ENTER)  // Optional: Press ENTER to confirm
		.perform();
		
		driver.switchTo().activeElement().sendKeys(Keys.TAB);
		actions.sendKeys(Keys.TAB).pause(Duration.ofSeconds(1)) // Pause to ensure field is ready
		.sendKeys("01/01/2030")  // Type the date
		.sendKeys(Keys.ENTER)  // Optional: Press ENTER to confirm
		.perform();
		
		driver.switchTo().activeElement().sendKeys(Keys.TAB, Keys.TAB, Keys.TAB, Keys.ENTER);
		
		Thread.sleep(2000);
		driver.close();

	
	}
	
	@Test(groups = {"Sanity"})
	public void User_role_mapping_Creation() throws InterruptedException
	{
		WebDriverManager.firefoxdriver().setup();
		
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
		
         driver.get("https://wow-stg.eflag.in/");
		
		driver.findElementById("user_email").sendKeys("project@eflag.ai");
		driver.findElementById("user_password").sendKeys("12345678");
		driver.findElementByName("commit").click();
		
		driver.findElementByXPath("//a[@href='/master-management']//div[@class='MuiListItemIcon-root css-1d8x8d7']//*[name()='svg']").click();
		
		
		//user role mapping
				driver.findElementByXPath("//a[@href='/master-management']//div[@class='MuiListItemIcon-root css-1d8x8d7']//*[name()='svg']").click();
				
				driver.findElementByXPath("//p[normalize-space()='User Role Mapping']").click();

				
				//driver.findElementByXPath("//button[@type='button'andtext()='Add New Data']").click();
				
				driver.findElementByXPath("//button[@type='button'  and text()='Add New Data' and  @tabindex='0']").click();
				

				
				
				driver.switchTo().activeElement().sendKeys(Keys.TAB, "QA test 4", Keys.TAB, Keys.TAB, "QAtest2@gmail.com", Keys.TAB, "9988776677");
				
				driver.switchTo().activeElement().sendKeys(Keys.TAB, Keys.ENTER);
				
				driver.findElementByXPath("/html/body/div[5]/div[3]/ul/li[3]").click();
				
				//driver.findElementByXPath("//button[@type='button'  and text()='Add New Data' and  @tabindex='0']").is
				
				Actions actions = new Actions(driver);
				actions.sendKeys(Keys.TAB).pause(Duration.ofSeconds(1)) // Pause to ensure field is ready
				.sendKeys("01/01/2020")  // Type the date
				.sendKeys(Keys.ENTER)  // Optional: Press ENTER to confirm
				.perform();
				
				driver.switchTo().activeElement().sendKeys(Keys.TAB);
				actions.sendKeys(Keys.TAB).pause(Duration.ofSeconds(1)) // Pause to ensure field is ready
				.sendKeys("01/01/2030")  // Type the date
				.sendKeys(Keys.ENTER,Keys.TAB,Keys.TAB,"we34")  // Optional: Press ENTER to confirm
				.perform();
				
				driver.switchTo().activeElement().sendKeys(Keys.TAB, Keys.TAB,  Keys.ENTER);
				
				
				Thread.sleep(2000);
				driver.close();
				
				
				
	}
	
	@Test(groups = {"Smoke"} )
	public void Role_master_list() throws InterruptedException
	{
		WebDriverManager.firefoxdriver().setup();
		
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
		
         driver.get("https://wow-stg.eflag.in/");
		
		driver.findElementById("user_email").sendKeys("project@eflag.ai");
		driver.findElementById("user_password").sendKeys("12345678");
		driver.findElementByName("commit").click();
		
		driver.findElementByXPath("//a[@href='/master-management']//div[@class='MuiListItemIcon-root css-1d8x8d7']//*[name()='svg']").click();
		
		
		//Role master list
		
		driver.findElementByXPath("//a[@href='/master-management/role_master']//div[@class='MuiPaper-root MuiPaper-elevation MuiPaper-rounded MuiPaper-elevation3 MuiCard-root card css-14rmpk9']//div[@class='MuiCardContent-root card-content css-15q2cw4']//div[@class='MuiBox-root css-1nk2ei3']").click();
		

		Thread.sleep(2000);
		driver.close();
}
	
	@Test
	public void user_role_mapping_list() throws InterruptedException
	{
		
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver();
		
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
		
		driver.get("https://wow-stg.eflag.in/");
		
		driver.findElementById("user_email").sendKeys("project@eflag.ai");
		driver.findElementById("user_password").sendKeys("12345678");
		driver.findElementByName("commit").click();
		
		driver.findElementByXPath("//a[@href='/master-management']//div[@class='MuiListItemIcon-root css-1d8x8d7']//*[name()='svg']").click();
		
		
		//user role mapping list
				
		driver.findElementByXPath("//a[@href='/master-management']//div[@class='MuiListItemIcon-root css-1d8x8d7']//*[name()='svg']").click();
				
				
		driver.findElementByXPath("//p[normalize-space()='User Role Mapping']").click();
		
		Thread.sleep(2000);
		driver.close();
	}

	@Test
	public void Vendor_Master_List() throws InterruptedException
	{
		WebDriverManager.firefoxdriver().setup();
		
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
		
         driver.get("https://wow-stg.eflag.in/");
		
		driver.findElementById("user_email").sendKeys("project@eflag.ai");
		driver.findElementById("user_password").sendKeys("12345678");
		driver.findElementByName("commit").click();
		
		driver.findElementByXPath("//a[@href='/master-management']//div[@class='MuiListItemIcon-root css-1d8x8d7']//*[name()='svg']").click();
		
		
		//Vendor master list
		
        driver.findElementByXPath("//a[@href='/master-management/vendor_master']//div[@class='MuiPaper-root MuiPaper-elevation MuiPaper-rounded MuiPaper-elevation3 MuiCard-root card css-14rmpk9']//div[@class='MuiCardContent-root card-content css-15q2cw4']//div[@class='MuiBox-root css-1nk2ei3']").click();
		
        
        Thread.sleep(2000);
		driver.close();
	}
@Test
	
	public void Vendor_master_list_Creation() throws InterruptedException
	{
		
		
			WebDriverManager.firefoxdriver().setup();
			
			FirefoxDriver driver = new FirefoxDriver();
			
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
			
	         driver.get("https://wow-stg.eflag.in/");
			
			driver.findElementById("user_email").sendKeys("project@eflag.ai");
			driver.findElementById("user_password").sendKeys("12345678");
			driver.findElementByName("commit").click();
			
			driver.findElementByXPath("//a[@href='/master-management']//div[@class='MuiListItemIcon-root css-1d8x8d7']//*[name()='svg']").click();
			
			
			//Vendor master creation
			
	        driver.findElementByXPath("//a[@href='/master-management/vendor_master']//div[@class='MuiPaper-root MuiPaper-elevation MuiPaper-rounded MuiPaper-elevation3 MuiCard-root card css-14rmpk9']//div[@class='MuiCardContent-root card-content css-15q2cw4']//div[@class='MuiBox-root css-1nk2ei3']").click();
			
			driver.findElementByXPath("//button[normalize-space()='Add New Data' and text()='Add New Data']").click();
			
			driver.switchTo().activeElement().sendKeys(Keys.TAB,"Test vendor", Keys.TAB);
			
			Actions actions = new Actions(driver);
			actions.sendKeys(Keys.TAB).pause(Duration.ofSeconds(1)) // Pause to ensure field is ready
			.sendKeys("01/01/2020")  // Type the date
			.sendKeys(Keys.ENTER)  // Optional: Press ENTER to confirm
			.perform();
			
			driver.switchTo().activeElement().sendKeys(Keys.TAB);
			actions.sendKeys(Keys.TAB).pause(Duration.ofSeconds(1)) // Pause to ensure field is ready
			.sendKeys("01/01/2030")  // Type the date
			.sendKeys(Keys.ENTER)  // Optional: Press ENTER to confirm
			.perform();
			
			driver.switchTo().activeElement().sendKeys(Keys.TAB, Keys.TAB, Keys.TAB, Keys.ENTER);
			
			Thread.sleep(2000);
			driver.close();
		}
@Test

public void Status_master_list() throws InterruptedException
{
	
	
		WebDriverManager.firefoxdriver().setup();
		
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
		
         driver.get("https://wow-stg.eflag.in/");
		
		driver.findElementById("user_email").sendKeys("project@eflag.ai");
		driver.findElementById("user_password").sendKeys("12345678");
		driver.findElementByName("commit").click();
		
		driver.findElementByXPath("//a[@href='/master-management']//div[@class='MuiListItemIcon-root css-1d8x8d7']//*[name()='svg']").click();
		
		
		//Status master list
		
		driver.findElementByXPath("//a[@href='/master-management/status_master']//div[@class='MuiPaper-root MuiPaper-elevation MuiPaper-rounded MuiPaper-elevation3 MuiCard-root card css-14rmpk9']//div[@class='MuiCardContent-root card-content css-15q2cw4']//div[@class='MuiBox-root css-1nk2ei3']").click();   
		
		Thread.sleep(2000);
		driver.close();

}

@Test

public void Status_master_Creation() throws InterruptedException
{
	
	
		WebDriverManager.firefoxdriver().setup();
		
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
		
         driver.get("https://wow-stg.eflag.in/");
		
		driver.findElementById("user_email").sendKeys("project@eflag.ai");
		driver.findElementById("user_password").sendKeys("12345678");
		driver.findElementByName("commit").click();
		
		driver.findElementByXPath("//a[@href='/master-management']//div[@class='MuiListItemIcon-root css-1d8x8d7']//*[name()='svg']").click();
		
		
		//Status master Creation
		
		driver.findElementByXPath("//a[@href='/master-management/status_master']//div[@class='MuiPaper-root MuiPaper-elevation MuiPaper-rounded MuiPaper-elevation3 MuiCard-root card css-14rmpk9']//div[@class='MuiCardContent-root card-content css-15q2cw4']//div[@class='MuiBox-root css-1nk2ei3']").click();   
	
		
		driver.findElementByXPath("//button[normalize-space()='Add New Data' and text()='Add New Data']").click();
		
		driver.switchTo().activeElement().sendKeys(Keys.TAB, "Test status");
		
		Actions actions = new Actions(driver);
		actions.sendKeys(Keys.TAB).pause(Duration.ofSeconds(1)) // Pause to ensure field is ready
		.sendKeys("01/01/2020")  // Type the date
		.sendKeys(Keys.ENTER)  // Optional: Press ENTER to confirm
		.perform();
		
		driver.switchTo().activeElement().sendKeys(Keys.TAB);
		actions.sendKeys(Keys.TAB).pause(Duration.ofSeconds(1)) // Pause to ensure field is ready
		.sendKeys("01/01/2030")  // Type the date
		.sendKeys(Keys.ENTER)  // Optional: Press ENTER to confirm
		.perform();
		
		driver.switchTo().activeElement().sendKeys(Keys.TAB, Keys.TAB, Keys.TAB, Keys.ENTER);
		
		
		Thread.sleep(2000);
		driver.close();
	}
		
@Test

public void Task_master_list() throws InterruptedException
{
	
	
		WebDriverManager.firefoxdriver().setup();
		
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
		
         driver.get("https://wow-stg.eflag.in/");
		
		driver.findElementById("user_email").sendKeys("project@eflag.ai");
		driver.findElementById("user_password").sendKeys("12345678");
		driver.findElementByName("commit").click();
		
		driver.findElementByXPath("//a[@href='/master-management']//div[@class='MuiListItemIcon-root css-1d8x8d7']//*[name()='svg']").click();
		
		
		//Task master list
		
		driver.findElementByXPath("//a[@href='/master-management/task_details_master']//div[@class='MuiPaper-root MuiPaper-elevation MuiPaper-rounded MuiPaper-elevation3 MuiCard-root card css-14rmpk9']//div[@class='MuiCardContent-root card-content css-15q2cw4']//div[@class='MuiBox-root css-1nk2ei3']").click();


		Thread.sleep(2000);
		driver.close();

}
@Test

public void Task_master_creation() throws InterruptedException
{
	
	
		WebDriverManager.firefoxdriver().setup();
		
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
		
         driver.get("https://wow-stg.eflag.in/");
		
		driver.findElementById("user_email").sendKeys("project@eflag.ai");
		driver.findElementById("user_password").sendKeys("12345678");
		driver.findElementByName("commit").click();
		
		driver.findElementByXPath("//a[@href='/master-management']//div[@class='MuiListItemIcon-root css-1d8x8d7']//*[name()='svg']").click();
		
		
		//Task master creation
		
		driver.findElementByXPath("//a[@href='/master-management/task_details_master']//div[@class='MuiPaper-root MuiPaper-elevation MuiPaper-rounded MuiPaper-elevation3 MuiCard-root card css-14rmpk9']//div[@class='MuiCardContent-root card-content css-15q2cw4']//div[@class='MuiBox-root css-1nk2ei3']").click();

		driver.findElementByXPath("//button[normalize-space()='Add New Data' and text()='Add New Data']").click();
		
		driver.switchTo().activeElement().sendKeys(Keys.TAB, "Test task", Keys.TAB);
		
		Actions actions = new Actions(driver);
		actions.sendKeys(Keys.TAB).pause(Duration.ofSeconds(1)) // Pause to ensure field is ready
		.sendKeys("01/01/2020")  // Type the date
		.sendKeys(Keys.ENTER)  // Optional: Press ENTER to confirm
		.perform();
		
		driver.switchTo().activeElement().sendKeys(Keys.TAB);
		actions.sendKeys(Keys.TAB).pause(Duration.ofSeconds(1)) // Pause to ensure field is ready
		.sendKeys("01/01/2030")  // Type the date
		.sendKeys(Keys.ENTER)  // Optional: Press ENTER to confirm
		.perform();
		
		driver.switchTo().activeElement().sendKeys(Keys.TAB, Keys.TAB, Keys.TAB, Keys.ENTER);
		
		Thread.sleep(2000);
		driver.close();
	}
		
		

@Test

	public void User_location_mapping() throws InterruptedException
	{
		
		
			WebDriverManager.firefoxdriver().setup();
			
			FirefoxDriver driver = new FirefoxDriver();
			
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
			
	         driver.get("https://wow-stg.eflag.in/");
			
			driver.findElementById("user_email").sendKeys("project@eflag.ai");
			driver.findElementById("user_password").sendKeys("12345678");
			driver.findElementByName("commit").click();
			
			driver.findElementByXPath("//a[@href='/master-management']//div[@class='MuiListItemIcon-root css-1d8x8d7']//*[name()='svg']").click();
			
			
			//user location mapping
			
          driver.findElementByXPath("//p[normalize-space()='Mapping of user and location']").click();
          
          Thread.sleep(2000);
  		    driver.close();
			
}

	

}
