package ifa;

	

	import org.testng.annotations.Test;
	import java.util.concurrent.TimeUnit;
	import org.openqa.selenium.By;
	import org.openqa.selenium.Keys;
	import org.openqa.selenium.firefox.FirefoxDriver;
	import org.testng.annotations.Test;
	import io.github.bonigarcia.wdm.WebDriverManager;

	public class IfabulkCreateLeadsWithNames {

	    @Test(invocationCount = 0)
	    public void bulkCreateLeads() throws InterruptedException {
	        String[] names = {
	            "John", "Latha", "Raman", "Chirakash",
	            "Aarav", "Diya", "Neha", "Rohit", "Priya", "Sanjay",
	            "Kiran", "Sneha", "Rahul", "Megha", "Vikram", "Anjali",
	            "Manoj", "Pooja", "Suresh", "Divya", "Karthik", "Swathi",
	            "Arjun", "Lakshmi", "Vinay", "Nikita", "Harsha", "Rekha",
	            "Siddharth", "Kavya", "Girish", "Anusha", "Deepak", "Radhika",
	            "Abhishek", "Shreya", "Tarun", "Preethi", "Naveen", "Ishita",
	            "Jay", "Yamini", "Kunal", "Smitha", "Aditya", "Bhavana",
	            "Suraj", "Chaitra", "Ritesh", "Varsha", "Amit", "Lavanya",
	            "Shyam", "Madhu", "Sachin Prasad", "Tanvi raj"
	        };

	        WebDriverManager.firefoxdriver().setup();
	        FirefoxDriver driver = new FirefoxDriver();

	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

	        driver.get("https://qa.ifaclick.com/login");

	        driver.findElementById("email").sendKeys("venkatesh.prasad@techcanopy.com");
	        driver.findElementById("password").sendKeys("Manuvenky7#");
	        driver.findElementByXPath("//button[@type='submit']").click();
	        driver.findElement(By.xpath("//span[text()='Leads']")).click();

	        for (int i = 0; i < names.length; i++) {
	            String name = names[i];
	            String email = name.toLowerCase() + i + "@gmail.com";
	            String phone = "998874" + String.format("%04d", i);

	            driver.findElement(By.xpath("//button[text()=' Add Lead']")).click();
	            Thread.sleep(1000);

	            driver.findElement(By.id("name")).sendKeys(name);
	            driver.findElement(By.id("email")).sendKeys(email);
	            driver.findElement(By.id("phone")).sendKeys(phone);

	            driver.switchTo().activeElement().sendKeys(Keys.TAB, Keys.ENTER);
	            driver.switchTo().activeElement().sendKeys(Keys.ARROW_DOWN);
	            driver.switchTo().activeElement().sendKeys(Keys.ARROW_DOWN);
	            driver.switchTo().activeElement().sendKeys(Keys.ENTER);

	            driver.findElement(By.xpath("//button[@type='submit']")).click();
	            Thread.sleep(2000);
	        }

	        driver.quit();
	    }
	}



