package Asset_Management_Test;

import org.testng.annotations.Test;
import java.io.File;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import org.testng.Assert;


import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;


//@Listeners(Asset_management_Test_Cases.class)  
//public class Asset_management_Test_Cases implements ITestListener {



  @Listeners(List_Class.class)

  
  
  class Asset_management_Test_Cases {
	
   // private static WebDriver driver;

	

	
	
	

	@Test(priority = 1)
	public void Asset_List() throws InterruptedException
	{	
		
		//headless config
		FirefoxOptions options = new FirefoxOptions();
		if (System.getProperty("headless", "false").equals("true")) {
			options.setHeadless(true);
		}
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver(options);
			
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
		
		driver.get("https://asset-management-stg.eflag.in");
		
		//List of all assets   Tc1
		driver.findElementById("user_email").sendKeys("project@eflag.ai");
		driver.findElementById("user_password").sendKeys("12345678");
		driver.findElementByName("commit").click();
		System.out.println("Test case 1");
		
		Thread.sleep(2000);
		driver.close();
		
		
	}
	@Test(priority=2)
	public void Asset_Display() throws InterruptedException
	{
		FirefoxOptions options = new FirefoxOptions();
		if (System.getProperty("headless", "false").equals("true")) {
			options.setHeadless(true);
		}
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver(options);
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
		
		driver.get("https://asset-management-stg.eflag.in");
		
		driver.findElementById("user_email").sendKeys("project@eflag.ai");
		driver.findElementById("user_password").sendKeys("12345678");
		driver.findElementByName("commit").click();
		
		//Opening an asset TC2

		
		
		 
		
		System.out.println("Test case 2");

		Thread.sleep(2000);
		driver.close();	
		 }

	
	
	   
	@Test(priority=3)
	public void History_Of_All_Asset() throws InterruptedException
	{
		//headless config
		FirefoxOptions options = new FirefoxOptions();
		if (System.getProperty("headless", "false").equals("true")) {
			options.setHeadless(true);
		}
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver(options);
		
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
		
		driver.get("https://asset-management-stg.eflag.in");
		
		driver.findElementById("user_email6").sendKeys("project@eflag.ai");
		driver.findElementById("user_password").sendKeys("12345678");
		driver.findElementByName("commit").click();
		
		//History of an all asset TC3
		
		driver.findElementByXPath("//a[@class='MuiListItem-root MuiListItem-gutters MuiListItem-padding css-lul6hs']");
		
		
		driver.findElementByXPath("//tbody/tr[1]/td[11]/button[1]").click();
		
		
		
		
		driver.close();

		
		
		
		
		
			
	}
	
	
	@Test
	public void Asset_Status_Change() throws InterruptedException
	{
		//headless config
		FirefoxOptions options = new FirefoxOptions();
		if (System.getProperty("headless", "false").equals("true")) {
			options.setHeadless(true);
		}
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver(options);
		
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
		
		driver.get("https://asset-management-stg.eflag.in");
		
		//status change   TC4
		driver.findElementById("user_email").sendKeys("project@eflag.ai");
		driver.findElementById("user_password").sendKeys("12345678");
		driver.findElementByName("commit").click();
		
		driver.findElementByXPath("//tbody/tr[1]/td[1]/span[1]/input[1]").click();
		driver.findElementByXPath("//button[normalize-space()='Edit Assets']").click();
		
		driver.switchTo().activeElement().sendKeys(Keys.TAB, "status change", Keys.ARROW_DOWN, Keys.ENTER);
		
		driver.switchTo().activeElement().sendKeys(Keys.TAB, "active", Keys.ARROW_DOWN, Keys.ENTER);
		
		driver.switchTo().activeElement().sendKeys(Keys.TAB, "Test", Keys.TAB, Keys.TAB, Keys.ENTER);
		
	}
	
	@Test
	public void Asset_Relocationin() throws InterruptedException
	{
		//headless config
		FirefoxOptions options = new FirefoxOptions();
		if (System.getProperty("headless", "false").equals("true")) {
			options.setHeadless(true);
		}
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver(options);
		
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
		
		driver.get("https://asset-management-stg.eflag.in");
		
		//Asset relocation for an asset  TC5


		driver.findElementById("user_email").sendKeys("project@eflag.ai");
		driver.findElementById("user_password").sendKeys("12345678");
		driver.findElementByName("commit").click();
		
		driver.findElementByXPath("//tbody/tr[1]/td[1]/span[1]/input[1]").click();
		driver.findElementByXPath("//button[normalize-space()='Edit Assets']").click();
		
		driver.switchTo().activeElement().sendKeys(Keys.TAB, "Asset Relocation", Keys.ARROW_DOWN, Keys.ENTER);
		
		driver.switchTo().activeElement().sendKeys(Keys.TAB, "Test Loc", Keys.ARROW_DOWN, Keys.ENTER);
		
		driver.switchTo().activeElement().sendKeys(Keys.TAB, "65", Keys.TAB, "120", Keys.TAB,"Tested");
		
		driver.switchTo().activeElement().sendKeys(Keys.TAB, Keys.TAB, Keys.ENTER);
		
		Thread.sleep(2000);
		driver.close();
		
	}
	
	   
	@Test
	public void Permanent_Structur_Removal() throws InterruptedException
	{
		//headless config
		FirefoxOptions options = new FirefoxOptions();
		if (System.getProperty("headless", "false").equals("true")) {
			options.setHeadless(true);
		}
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver(options);
		
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
		
		driver.get("https://asset-management-stg.eflag.in");
		
		//Permanent Structure Removal  TC6


		driver.findElementById("user_email").sendKeys("project@eflag.ai");
		driver.findElementById("user_password").sendKeys("12345678");
		driver.findElementByName("commit").click();
		
		driver.findElementByXPath("//tbody/tr[1]/td[1]/span[1]/input[1]").click();
		driver.findElementByXPath("//button[normalize-space()='Edit Assets']").click();
		
		driver.switchTo().activeElement().sendKeys(Keys.TAB, "Permanent Structure Removal", Keys.ARROW_DOWN, Keys.ENTER);
		
		driver.switchTo().activeElement().sendKeys(Keys.TAB, "tested",Keys.TAB,Keys.TAB, Keys.ENTER);
		
		System.out.println("removed successfully");
		
		
		Thread.sleep(2000);
		driver.close();

	}
	
	@Test
	public void Medium_Type_Conversion() throws InterruptedException
	{
		//headless config
		FirefoxOptions options = new FirefoxOptions();
		if (System.getProperty("headless", "false").equals("true")) {
			options.setHeadless(true);
		}
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver(options);
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
		
		driver.get("https://asset-management-stg.eflag.in");
		
		//Medium Type Conversion  TC8


		driver.findElementById("user_email").sendKeys("project@eflag.ai");
		driver.findElementById("user_password").sendKeys("12345678");
		driver.findElementByName("commit").click();
		
		driver.findElementByXPath("//tbody/tr[1]/td[1]/span[1]/input[1]").click();
		driver.findElementByXPath("//button[normalize-space()='Edit Assets']").click();
		
		driver.switchTo().activeElement().sendKeys(Keys.TAB, "Medium Type Conversion", Keys.ARROW_DOWN, Keys.ENTER);
        driver.switchTo().activeElement().sendKeys(Keys.TAB, "tested",Keys.TAB,Keys.TAB, Keys.ENTER);
		
		System.out.println("converted successfully");
		
	    
		Thread.sleep(2000);
		driver.close();
       
	}
	   

	@Test
	public void Media_Type_Conversion() throws InterruptedException
	{
		//headless config
		FirefoxOptions options = new FirefoxOptions();
		if (System.getProperty("headless", "false").equals("true")) {
			options.setHeadless(true);
		}
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver(options);
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
		
		driver.get("https://asset-management-stg.eflag.in");
		
		//Media Type Conversion TC8


		driver.findElementById("user_email").sendKeys("project@eflag.ai");
		driver.findElementById("user_password").sendKeys("12345678");
		driver.findElementByName("commit").click();
		
		driver.findElementByXPath("//tbody/tr[1]/td[1]/span[1]/input[1]").click();
		driver.findElementByXPath("//button[normalize-space()='Edit Assets']").click();
		
		driver.switchTo().activeElement().sendKeys(Keys.TAB, "Media Type Conversion", Keys.ARROW_DOWN, Keys.ENTER);
        driver.switchTo().activeElement().sendKeys(Keys.TAB, "tested",Keys.TAB,Keys.TAB, Keys.ENTER);
		
		System.out.println("converted successfully");
		
		Thread.sleep(2000);
		driver.close();

	}
	   
	@Test
	public void Individual_Asset_History() throws InterruptedException
	{
		//headless config
		FirefoxOptions options = new FirefoxOptions();
		if (System.getProperty("headless", "false").equals("true")) {
			options.setHeadless(true);
		}
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver(options);
		
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
		
		driver.get("https://asset-management-stg.eflag.in");


		driver.findElementById("user_email").sendKeys("project@eflag.ai");
		driver.findElementById("user_password").sendKeys("12345678");
		driver.findElementByName("commit").click();
		
		//History of an individual asset  TC9
		
		driver.findElementByXPath("//tbody/tr[1]/td[1]/span[1]/input[1]").click();
		driver.findElementByXPath("//tbody/tr[1]/td[11]/button[1]").click();
		
		
		Thread.sleep(2000);
		driver.close();
		

	}
	    
	@Test
	public void User_Role_Map() throws InterruptedException
	{
		//headless config
		FirefoxOptions options = new FirefoxOptions();
		if (System.getProperty("headless", "false").equals("true")) {
			options.setHeadless(true);
		}
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver(options);
		
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
		
		driver.get("https://asset-management-stg.eflag.in");

		driver.findElementById("user_email").sendKeys("project@eflag.ai");
		driver.findElementById("user_password").sendKeys("12345678");
		driver.findElementByName("commit").click();
		
        //user role mapping        TC10 
		driver.findElementByXPath("//a[@href='/master-management']//div[@class='MuiListItemIcon-root css-1d8x8d7']//*[name()='svg']").click();
		
		driver.findElementByXPath("//p[normalize-space()='User Role Mapping']").click();
		
		Thread.sleep(2000);
		driver.close();
		
	
	}

	@Test
	public void Role_Master_List() throws InterruptedException
	{
		//headless config
		FirefoxOptions options = new FirefoxOptions();
		if (System.getProperty("headless", "false").equals("true")) {
			options.setHeadless(true);
		}
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver(options);
		
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
		
		driver.get("https://asset-management-stg.eflag.in");

		driver.findElementById("user_email").sendKeys("project@eflag.ai");
		driver.findElementById("user_password").sendKeys("12345678");
		driver.findElementByName("commit").click();
		
         //Role master      TC11 
		
		driver.findElementByXPath("//a[@href='/master-management']//div[@class='MuiListItemIcon-root css-1d8x8d7']//*[name()='svg']").click();
		
		driver.findElementByXPath("//a[@href='/master-management/role_master']//div[@class='MuiPaper-root MuiPaper-elevation MuiPaper-rounded MuiPaper-elevation3 MuiCard-root card css-14rmpk9']//div[@class='MuiCardContent-root card-content css-15q2cw4']//div[@class='MuiBox-root css-1nk2ei3']").click();

		
		Thread.sleep(2000);
		driver.close();
	
	}
        
	@Test  
	public void Role_Master_creation() throws InterruptedException
	{
		//headless config
		FirefoxOptions options = new FirefoxOptions();
		if (System.getProperty("headless", "false").equals("true")) {
			options.setHeadless(true);
		}
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver(options);
		
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
		
		driver.get("https://asset-management-stg.eflag.in");


		driver.findElementById("user_email").sendKeys("project@eflag.ai");
		driver.findElementById("user_password").sendKeys("12345678");
		driver.findElementByName("commit").click();
		
         //Role master creation TC12
		driver.findElementByXPath("//a[@href='/master-management']//div[@class='MuiListItemIcon-root css-1d8x8d7']//*[name()='svg']").click();
		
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
	
	@Test
	public void User_Role_Map_Creation() throws InterruptedException
	{
		//headless config
		FirefoxOptions options = new FirefoxOptions();
		if (System.getProperty("headless", "false").equals("true")) {
			options.setHeadless(true);
		}
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver(options);
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
		
		driver.get("https://asset-management-stg.eflag.in");


		driver.findElementById("user_email").sendKeys("project@eflag.ai");
		driver.findElementById("user_password").sendKeys("12345678");
		driver.findElementByName("commit").click();
		
		//user role map creation Tc13
		driver.findElementByXPath("//a[@href='/master-management']//div[@class='MuiListItemIcon-root css-1d8x8d7']//*[name()='svg']").click();
		
		driver.findElementByXPath("//p[normalize-space()='User Role Mapping']").click();

		
		//driver.findElementByXPath("//button[@type='button'andtext()='Add New Data']").click();
		
		driver.findElementByXPath("//button[@type='button'  and text()='Add New Data' and  @tabindex='0']").click();
		

		
		
		driver.switchTo().activeElement().sendKeys(Keys.TAB, "QA test 3", Keys.TAB, Keys.TAB, "QAtest2@gmail.com", Keys.TAB, "9988776677");
		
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
	
	@Test
	public void User_Role_Map_List() throws InterruptedException
	{
		
		//headless config
		FirefoxOptions options = new FirefoxOptions();
		if (System.getProperty("headless", "false").equals("true")) {
			options.setHeadless(true);
		}
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver(options);
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
		
		driver.get("https://asset-management-stg.eflag.in");


		driver.get("https://asset-management-stg.eflag.in");


		driver.findElementById("user_email").sendKeys("project@eflag.ai");
		driver.findElementById("user_password").sendKeys("12345678");
		driver.findElementByName("commit").click();
		
        driver.findElementByXPath("//a[@href='/master-management']//div[@class='MuiListItemIcon-root css-1d8x8d7']//*[name()='svg']").click();
        
        
        //user role mapping list TC14
		
		driver.findElementByXPath("//p[normalize-space()='User Role Mapping']").click();

		
		Thread.sleep(2000);
		driver.close();
	}
  }

	    








	
	
	
	


