package Booking_Form_Test;

import org.testng.annotations.Test;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BF_Testcases {
	
	
	

	@Test
	public void Booking_form_list () throws InterruptedException
	{
		
		
		
		WebDriverManager.chromedriver().setup();
		 FirefoxDriver driver = new FirefoxDriver();

		driver.get("https://booking-form-stg.eflag.in");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
		driver.findElementById("user_email").sendKeys("project@eflag.ai");
		driver.findElementById("user_password").sendKeys("12345678");
		driver.findElementByName("commit").click();
		
		driver.findElementByXPath("//button[@type='button']").click();
		
		//Booking form list 
		String title = driver.getTitle();
		
		System.out.println(title);
		
		Thread.sleep(2000);
		driver.close();
	}
	@Test
	public void Open_Booking_Form()
	{
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver();

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);

		driver.get("https://booking-form-stg.eflag.in");
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
		driver.findElementById("user_email").sendKeys("project@eflag.ai");
		driver.findElementById("user_password").sendKeys("12345678");
		driver.findElementByName("commit").click();

		driver.findElementByXPath("//button[@type='button']").click();


		//Opening the existing booking form

		driver.findElementByXPath("//p[@class='MuiTypography-root MuiTypography-body1 css-13436kc']").click();
		driver.navigate().back();
		driver.close();

		
		
	}


	@Test
	public static void Help_Video()
		
	
	{
		
		WebDriverManager.firefoxdriver().setup();
		  FirefoxDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
		driver.get("https://booking-form-stg.eflag.in");
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
		driver.findElementById("user_email").sendKeys("project@eflag.ai");
		driver.findElementById("user_password").sendKeys("12345678");
		driver.findElementByName("commit").click();
		
		driver.findElementByXPath("//button[@type='button']").click();
		
		
		//help video
		driver.findElement(By.xpath("//li[@button='true']")).click();
		driver.close();
	}
	@Test
	public void Mste_Mastermanagement()
	{
		
		
		WebDriverManager.chromedriver().setup();
		 FirefoxDriver driver = new FirefoxDriver();

			driver.get("https://booking-form-stg.eflag.in");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
		driver.findElementById("user_email").sendKeys("project@eflag.ai");
		driver.findElementById("user_password").sendKeys("12345678");
		driver.findElementByName("commit").click();
		
		driver.findElementByXPath("//button[@type='button']").click();
		
		
		//Master management
		
		driver.findElementByXPath("//a[@class='MuiListItem-root MuiListItem-gutters MuiListItem-padding css-1peasaq']//div[@class='MuiListItemIcon-root css-1d8x8d7']//*[name()='svg']").click();
		
		String title = driver.getTitle();
		
		System.out.println(title);
		
		driver.navigate().back();
		driver.close();
		
	
	}
	@Test
	public void Create_BF_validation_Check()
	{
	
	WebDriverManager.chromedriver().setup();
	 FirefoxDriver driver = new FirefoxDriver();

		driver.get("https://booking-form-stg.eflag.in");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
	driver.findElementById("user_email").sendKeys("project@eflag.ai");
	driver.findElementById("user_password").sendKeys("12345678");
	driver.findElementByName("commit").click();
	
	driver.findElementByXPath("//button[@type='button']").click();
	
	
	//Create booking form---saving booking form and checking the validation message
	
	
	driver.findElementByXPath("//button[normalize-space()='Create Booking Form']").click();
	
	
	  org.openqa.selenium.JavascriptExecutor js = (JavascriptExecutor)driver;
	  
      js.executeScript("window.scrollBy(0,3000)");
      
      
      driver.findElementByXPath("//button[normalize-space()='Save Booking Form']").click();
      
      driver.navigate().back();
      
      driver.close();
	  
	}
	
	@Test
	public void Creating_New_Role_Master()
	{
		
		WebDriverManager.firefoxdriver().setup();
		 FirefoxDriver driver = new FirefoxDriver();
			driver.get("https://booking-form-stg.eflag.in");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
		driver.findElementById("user_email").sendKeys("project@eflag.ai");
		driver.findElementById("user_password").sendKeys("12345678");
		driver.findElementByName("commit").click();
		
		
		
		
		//Creating a new role master
		driver.findElementByXPath("//button[@type='button']").click();
		
		driver.findElementByXPath("//a[@class='MuiListItem-root MuiListItem-gutters MuiListItem-padding css-1peasaq']//div[@class='MuiListItemIcon-root css-1d8x8d7']//*[name()='svg']").click();

		driver.findElementByXPath("//p[normalize-space()='List of Roles']").click();
		driver.findElementByXPath("//button[normalize-space()='Add New Data']").click();
		  
		driver.findElementById(":r1v:").sendKeys("QA Automation test3");
		  
		driver.switchTo().activeElement().sendKeys(Keys.TAB);
		  
		  Actions actions = new Actions(driver);
		  actions.sendKeys(Keys.TAB).pause(Duration.ofSeconds(1)) // Pause to ensure field is ready
		         .sendKeys("01/01/2025")  // Type the date
		         .sendKeys(Keys.ENTER)  // Optional: Press ENTER to confirm
		         .perform();
		  
		  
		  driver.switchTo().activeElement().sendKeys(Keys.TAB);
		  actions.sendKeys(Keys.TAB).pause(Duration.ofSeconds(1)) // Pause to ensure field is ready
	         .sendKeys("01/01/2030")  // Type the date
	         .sendKeys(Keys.ENTER)  // Optional: Press ENTER to confirm
	         .perform();
		  
		  
		  driver.findElementByXPath("//button[@type='button'and text()='Add']").click();
		  
		  //new role master is created
		  driver.close();
		  
	}
	
	@Test
	public void Client_Master()
	{
		
		WebDriverManager.firefoxdriver().setup();
		 FirefoxDriver driver = new FirefoxDriver();
			driver.get("https://booking-form-stg.eflag.in");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
		driver.findElementById("user_email").sendKeys("project@eflag.ai");
		driver.findElementById("user_password").sendKeys("12345678");
		driver.findElementByName("commit").click();
		
		driver.findElementByXPath("//button[@type='button']").click();
		driver.findElementByXPath("//a[@class='MuiListItem-root MuiListItem-gutters MuiListItem-padding css-1peasaq']//div[@class='MuiListItemIcon-root css-1d8x8d7']//*[name()='svg']").click();

		
		//client master
		driver.findElementByXPath("//p[normalize-space()='List of Clients']").click();

		driver.close();
	}
	@Test
	public void User_Role_Map_Creation()
	{
		
		{

			WebDriverManager.firefoxdriver().setup();
			FirefoxDriver driver = new FirefoxDriver();
			driver.get("https://booking-form-stg.eflag.in");
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
			driver.findElementById("user_email").sendKeys("project@eflag.ai");
			driver.findElementById("user_password").sendKeys("12345678");
			driver.findElementByName("commit").click();


			//user role mapping creation


			driver.findElementByXPath("//button[@type='button']").click();
			driver.findElementByXPath("//a[@class='MuiListItem-root MuiListItem-gutters MuiListItem-padding css-1peasaq']//div[@class='MuiListItemIcon-root css-1d8x8d7']//*[name()='svg']").click();

			driver.findElementByXPath("//p[normalize-space()='List of Users']").click();

			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollBy(0,1000);"); // Scroll down by 1000 pixels

			driver.findElementByXPath("//button[normalize-space()='Add New Data']").click();



			driver.findElementById(":r25:").sendKeys("QA Automation 2");

			driver.switchTo().activeElement().sendKeys(Keys.TAB);
			Actions actions = new Actions(driver);
			actions.sendKeys(Keys.TAB).pause(Duration.ofSeconds(1)) // Pause to ensure field is ready
			.sendKeys("automationtest@gmail.com")  // Type the date
			.sendKeys(Keys.ENTER)  // Optional: Press ENTER to confirm
			.perform();

			driver.switchTo().activeElement().sendKeys(Keys.TAB);

			actions.sendKeys(Keys.TAB).pause(Duration.ofSeconds(1)) // Pause to ensure field is ready
			.sendKeys(Keys.ENTER)
			.sendKeys(Keys.ENTER)
			.perform();

			// driver.switchTo().activeElement().sendKeys(Keys.TAB);
			actions.sendKeys(Keys.TAB).pause(Duration.ofSeconds(1)) // Pause to ensure field is ready
			.sendKeys("01/01/2020")  // Type the date
			.sendKeys(Keys.ENTER)  // Optional: Press ENTER to confirm
			.perform();

			driver.switchTo().activeElement().sendKeys(Keys.TAB);
			actions.sendKeys(Keys.TAB).pause(Duration.ofSeconds(1)) // Pause to ensure field is ready
			.sendKeys("01/01/2030")  // Type the date
			.sendKeys(Keys.ENTER)  // Optional: Press ENTER to confirm
			.perform();


			driver.switchTo().activeElement().sendKeys(Keys.TAB);
			driver.switchTo().activeElement().sendKeys(Keys.TAB);

			actions.sendKeys("12qwe")
			.perform();

			driver.switchTo().activeElement().sendKeys(Keys.TAB);

			driver.switchTo().activeElement().sendKeys(Keys.TAB);
			actions.sendKeys(Keys.ENTER).perform();
			
			driver.navigate().back();


			driver.close();



		}


		}
	@Test
	public void credit_Master_click()
	{
		
		WebDriverManager.firefoxdriver().setup();
		 FirefoxDriver driver = new FirefoxDriver();
			driver.get("https://booking-form-stg.eflag.in");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
		driver.findElementById("user_email").sendKeys("project@eflag.ai");
		driver.findElementById("user_password").sendKeys("12345678");
		driver.findElementByName("commit").click();
		
		driver.findElementByXPath("//button[@type='button']").click();
		driver.findElementByXPath("//a[@class='MuiListItem-root MuiListItem-gutters MuiListItem-padding css-1peasaq']//div[@class='MuiListItemIcon-root css-1d8x8d7']//*[name()='svg']").click();

		
		//credit master click action
		driver.findElementByXPath("//p[normalize-space()='Creditor Master']").click();
		
		String title = driver.getTitle();
		
		System.out.println(title);
		
		driver.close();
	}


@Test
public void Emp_Master_Click() throws InterruptedException
{
	
	WebDriverManager.firefoxdriver().setup();
	 FirefoxDriver driver = new FirefoxDriver();
	driver.get("https://booking-form-stg.eflag.in");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
	driver.findElementById("user_email").sendKeys("project@eflag.ai");
	driver.findElementById("user_password").sendKeys("12345678");
	driver.findElementByName("commit").click();
	
	driver.findElementByXPath("//button[@type='button']").click();
	driver.findElementByXPath("//a[@class='MuiListItem-root MuiListItem-gutters MuiListItem-padding css-1peasaq']//div[@class='MuiListItemIcon-root css-1d8x8d7']//*[name()='svg']").click();

	
	//employee master click action
	driver.findElementByXPath("//body/div[@id='root']/div[@class='MuiBox-root css-2imjyh']/main[@class='MuiBox-root css-1lhfusu']/div[@class='MuiBox-root css-5uxyq9']/div[@class='MuiGrid-root MuiGrid-container MuiGrid-spacing-xs-2 css-1d1xnw8']/div[5]/div[1]/div[1]/div[1]").click();
	
	String title = driver.getTitle();
	
	System.out.println(title);
	Thread.sleep(2000);
	driver.close();
	
	
}


@Test
public void GST_Master_click() throws InterruptedException
{
	
	WebDriverManager.firefoxdriver().setup();
	 FirefoxDriver driver = new FirefoxDriver();
	driver.get("https://booking-form-stg.eflag.in");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
	driver.findElementById("user_email").sendKeys("project@eflag.ai");
	driver.findElementById("user_password").sendKeys("12345678");
	driver.findElementByName("commit").click();
	
	driver.findElementByXPath("//button[@type='button']").click();
	driver.findElementByXPath("//a[@class='MuiListItem-root MuiListItem-gutters MuiListItem-padding css-1peasaq']//div[@class='MuiListItemIcon-root css-1d8x8d7']//*[name()='svg']").click();

	
	//GST state master click action
	driver.findElementByXPath("//body/div[@id='root']/div[@class='MuiBox-root css-2imjyh']/main[@class='MuiBox-root css-1lhfusu']/div[@class='MuiBox-root css-5uxyq9']/div[@class='MuiGrid-root MuiGrid-container MuiGrid-spacing-xs-2 css-1d1xnw8']/div[6]/div[1]/div[1]/div[1]//*[name()='svg']//*[name()='path' and contains(@d,'M19 7H9c-1')]").click();
	driver.findElementByXPath("//button[text()='Close']").click();
	String title = driver.getTitle();
	
	System.out.println(title);
	
	Thread.sleep(2000);
	driver.close();
}

@Test
public void Ind_Master_click() throws InterruptedException
{
	
	WebDriverManager.firefoxdriver().setup();
	 FirefoxDriver driver = new FirefoxDriver();
		driver.get("https://booking-form-stg.eflag.in");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
	driver.findElementById("user_email").sendKeys("project@eflag.ai");
	driver.findElementById("user_password").sendKeys("12345678");
	driver.findElementByName("commit").click();
	
	driver.findElementByXPath("//button[@type='button']").click();
	driver.findElementByXPath("//a[@class='MuiListItem-root MuiListItem-gutters MuiListItem-padding css-1peasaq']//div[@class='MuiListItemIcon-root css-1d8x8d7']//*[name()='svg']").click();

	
	//Industry master click action
	driver.findElementByXPath("//p[normalize-space()='List of Industries']").click();
	
	Thread.sleep(2000);
	driver.close();
	
}
@Test

public void Create_Booking_Form_Add_Assets() throws InterruptedException
{
	WebDriverManager.firefoxdriver().setup();
	
FirefoxDriver driver = new FirefoxDriver();

driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
driver.get("https://booking-form-stg.eflag.in");
driver.findElementById("user_email").sendKeys("project@eflag.ai");
driver.findElementById("user_password").sendKeys("12345678");
driver.findElementByName("commit").click();
driver.findElementByXPath("//button[@type='button']").click();


//create and save the booking form with only add own asset details

driver.findElementByXPath("//button[normalize-space()='Create Booking Form']").click();


//driver.switchTo().activeElement().sendKeys(Keys.TAB,Keys.TAB,Keys.TAB,Keys.TAB,Keys.TAB, Keys.TAB, Keys.ARROW_DOWN, Keys.ARROW_DOWN);

driver.findElementByXPath("//input[@placeholder='Billing Name']").click();

driver.switchTo().activeElement().sendKeys(Keys.ARROW_UP, "Apna");

driver.switchTo().activeElement().sendKeys(Keys.ARROW_DOWN,Keys.ENTER);

JavascriptExecutor js = (JavascriptExecutor) driver;
js.executeScript("window.scrollBy(0,400)"); // Scroll down by 500 pixels

driver.switchTo().activeElement().sendKeys(Keys.TAB, Keys.TAB, Keys.TAB, Keys.TAB, Keys.TAB,"testQA@gamail.com");



//driver.findElementByXPath("//input[@id=':r1b:']").sendKeys("testQA@gmail.com");

driver.findElementByXPath("//input[@id=':r1e:']").sendKeys("9988776677");

//driver.findElementByXPath("//input[@id=':r1h:']").click();
driver.switchTo().activeElement().sendKeys(Keys.TAB, Keys.TAB);

Actions actions = new Actions(driver);
actions.sendKeys(Keys.TAB).pause(Duration.ofSeconds(1)) // Pause to ensure field is ready
.sendKeys("01/02/2025")  // Type the date
.sendKeys(Keys.ENTER)  // Optional: Press ENTER to confirm
.perform();


//driver.findElementByXPath("//input[@id=':r6j:' and @type='text']").click();
//driver.switchTo().activeElement().sendKeys(Keys.ARROW_DOWN,"prchase order",Keys.ARROW_DOWN,Keys.ENTER);

driver.switchTo().activeElement().sendKeys(Keys.TAB, Keys.TAB,"purchase order",Keys.ARROW_DOWN, Keys.ENTER);


js.executeScript("window.scrollBy(0,700)"); // Scroll down by 500 pixels

driver.switchTo().activeElement().sendKeys(Keys.TAB,Keys.TAB, "Marvel pictures", Keys.TAB,"Marvel pictures new promo");

//client name(later will be converted to dropdown)

driver.switchTo().activeElement().sendKeys(Keys.TAB,"Marvel client", Keys.TAB,Keys.ARROW_DOWN,"Automobiles", Keys.ARROW_DOWN, Keys.ENTER);

driver.findElementByXPath("//input[@id='originCity']").sendKeys("Mumbai");

driver.switchTo().activeElement().sendKeys(Keys.TAB,Keys.TAB,Keys.ARROW_DOWN,"Aman", Keys.ARROW_DOWN,Keys.ENTER);
driver.switchTo().activeElement().sendKeys(Keys.TAB,Keys.ARROW_DOWN,"Aman", Keys.ARROW_DOWN,Keys.ENTER);

driver.switchTo().activeElement().sendKeys(Keys.TAB,Keys.ARROW_DOWN,"Aman", Keys.ARROW_DOWN,Keys.ENTER);

driver.switchTo().activeElement().sendKeys(Keys.TAB,Keys.ARROW_DOWN,"Maharashtra", Keys.ARROW_DOWN,Keys.ENTER, Keys.TAB);

js.executeScript("window.scrollBy(0, 700)");

driver.findElementByXPath("//button[normalize-space()='Add Asset']").click();

//add own asset details pop up

driver.switchTo().activeElement().sendKeys(Keys.TAB,Keys.TAB,"mum", Keys.ARROW_DOWN, Keys.ENTER);
actions.sendKeys(Keys.TAB).pause(Duration.ofSeconds(1)) // Pause to ensure field is ready
.sendKeys("20/02/2025")  // Type the date
.sendKeys(Keys.ENTER)  // Optional: Press ENTER to confirm
.perform();

driver.switchTo().activeElement().sendKeys(Keys.TAB, Keys.TAB, "2", Keys.TAB, Keys.TAB, Keys.TAB, "9826", Keys.TAB, "150");


driver.switchTo().activeElement().sendKeys(Keys.TAB, Keys.TAB, Keys.TAB, Keys.TAB, Keys.TAB, Keys.TAB);

driver.switchTo().activeElement().sendKeys(Keys.TAB, Keys.TAB, Keys.TAB, Keys.TAB, Keys.TAB, Keys.ENTER);


js.executeScript("window.scrollBy(0,1100)");


driver.findElementByXPath("//button[normalize-space()='Save Booking Form']").click();


Thread.sleep(2000);
driver.close();

}

@Test

public void Global_Search_Filter() throws InterruptedException
{
	WebDriverManager.chromedriver().setup();
	 FirefoxDriver driver = new FirefoxDriver();

	driver.get("https://booking-form-stg.eflag.in");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
	driver.findElementById("user_email").sendKeys("project@eflag.ai");
	driver.findElementById("user_password").sendKeys("12345678");
	driver.findElementByName("commit").click();
	
	driver.findElementByXPath("//button[@type='button']").click();
	
    //Global search filter across all pages	(location as delhi)
	
	driver.switchTo().activeElement().sendKeys(Keys.TAB, Keys.TAB, Keys.TAB, Keys.TAB,Keys.TAB);
	driver.switchTo().activeElement().sendKeys(Keys.ENTER);
	
	driver.findElementByXPath("//input[@id=':r13:']").sendKeys("delhi");
	
	Thread.sleep(2000);
	driver.close();
	
	
	
	
}

@Test
public void Client_master_creation() throws InterruptedException
{
	
	WebDriverManager.firefoxdriver().setup();
	FirefoxDriver driver = new FirefoxDriver();
	
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
	driver.get("https://booking-form-stg.eflag.in");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
	driver.findElementById("user_email").sendKeys("project@eflag.ai");
	driver.findElementById("user_password").sendKeys("12345678");
	driver.findElementByName("commit").click();
	
	driver.findElementByXPath("//button[@type='button']").click();
	driver.findElementByXPath("//a[@class='MuiListItem-root MuiListItem-gutters MuiListItem-padding css-1peasaq']//div[@class='MuiListItemIcon-root css-1d8x8d7']//*[name()='svg']").click();
    
	
	// client type master creation
	
	driver.findElementByXPath("//a[@href='/master-management/client_type_master']//div[@class='MuiPaper-root MuiPaper-elevation MuiPaper-rounded MuiPaper-elevation3 MuiCard-root card css-14rmpk9']//div[@class='MuiCardContent-root card-content css-15q2cw4']//div[@class='MuiBox-root css-1nk2ei3']").click();
     
	driver.findElementByXPath("//button[normalize-space()='Add New Data']").click();
	
	
	
	driver.switchTo().activeElement().sendKeys(Keys.TAB,"Test client", Keys.TAB);
	Actions actions = new Actions(driver);
	
	
	
	actions.sendKeys(Keys.TAB).pause(Duration.ofSeconds(1)) 
	.sendKeys("01/01/2020")  // Type the date
	.sendKeys(Keys.ENTER)  // Optional: Press ENTER to confirm
	.perform();

	driver.switchTo().activeElement().sendKeys(Keys.TAB);
	actions.sendKeys(Keys.TAB).pause(Duration.ofSeconds(1)) 
	.sendKeys("01/01/2030")  // Type the date
	.sendKeys(Keys.ENTER)  // Optional: Press ENTER to confirm
	.perform();


	driver.switchTo().activeElement().sendKeys(Keys.TAB, Keys.TAB,Keys.TAB,Keys.ENTER);
	
	
	Thread.sleep(2000);
	driver.close();

}

@Test
public void main() throws InterruptedException
{
	
	WebDriverManager.firefoxdriver().setup();
	FirefoxDriver driver = new FirefoxDriver();
	
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
	driver.get("https://booking-form-stg.eflag.in");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
	driver.findElementById("user_email").sendKeys("project@eflag.ai");
	driver.findElementById("user_password").sendKeys("12345678");
	driver.findElementByName("commit").click();
	
	driver.findElementByXPath("//button[@type='button']").click();
	driver.findElementByXPath("//a[@class='MuiListItem-root MuiListItem-gutters MuiListItem-padding css-1peasaq']//div[@class='MuiListItemIcon-root css-1d8x8d7']//*[name()='svg']").click();
    
	
	// client type master list
	
	driver.findElementByXPath("//a[@href='/master-management/client_type_master']//div[@class='MuiPaper-root MuiPaper-elevation MuiPaper-rounded MuiPaper-elevation3 MuiCard-root card css-14rmpk9']//div[@class='MuiCardContent-root card-content css-15q2cw4']//div[@class='MuiBox-root css-1nk2ei3']").click();

	Thread.sleep(2000);
	
	driver.navigate().back();
	driver.close();
}
	
	@Test
	
	public void Approval_List() throws InterruptedException
	{
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		driver.get("https://booking-form-stg.eflag.in");
		driver.findElementById("user_email").sendKeys("project@eflag.ai");
		driver.findElementById("user_password").sendKeys("12345678");
		driver.findElementByName("commit").click();
		
		
		//Approval list		
				driver.findElementByXPath("//div[@id='root']//a[3]").click();
			
				Thread.sleep(2000);
				
				driver.navigate().back();
				
				driver.close();
	}
	
@Test
	
	public void Invoiced_booking_form() throws InterruptedException 
	{
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		driver.get("https://booking-form-stg.eflag.in");
		driver.findElementById("user_email").sendKeys("project@eflag.ai");
		driver.findElementById("user_password").sendKeys("12345678");
		driver.findElementByName("commit").click();
		driver.findElementByXPath("//button[@type='button']").click();
		Thread.sleep(2000);

		
		//Invoiced booking form 
		
		driver.findElementByXPath("//a[@href='/invoice-bookings']//div[@class='MuiListItemIcon-root css-1d8x8d7']").click();
		
		driver.navigate().back();
		driver.close();
		
		
	}
@Test
public void Asset_Availability()
{
	WebDriverManager.firefoxdriver().setup();
	FirefoxDriver driver = new FirefoxDriver();

	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);

	driver.get("https://booking-form-stg.eflag.in");
	driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
	driver.findElementById("user_email").sendKeys("project@eflag.ai");
	driver.findElementById("user_password").sendKeys("12345678");
	driver.findElementByName("commit").click();

	driver.findElementByXPath("//button[@type='button']").click();


	//Asset availability
	
	driver.findElementByXPath("//span[@class='MuiTypography-root MuiTypography-body1 MuiListItemText-primary css-fyswvn'][normalize-space()='Asset Availability']").click();
	
	
	
	
	
}


	
    
}





		  
	
	

	



    
