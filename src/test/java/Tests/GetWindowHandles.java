package Tests;

import org.testng.annotations.Test;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class GetWindowHandles {


	@Test
	public void main() throws InterruptedException

	{
		WebDriverManager.firefoxdriver().setup();

		FirefoxDriver driver = new FirefoxDriver();

		driver.manage().window().maximize();

		driver.get("https://demo.automationtesting.in/Windows.html");

		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

		//Test steps:-

		//		1️⃣ You are inside Parent window → you store its ID
		//		2️⃣ A new tab opens → now there are 2 window IDs
		//		3️⃣ You compare → whichever isn’t equal to parent = child
		//		4️⃣ Switch to child → do actions
		//		5️⃣ After completing, switch back using parent ID

		//Parent ID
        String ParentID = driver.getWindowHandle();

		//step 2,3 and 4
		driver.findElementByXPath("//button[@class='btn btn-info']").click();

		Set<String> allIds = driver.getWindowHandles();

		for(String x:allIds)

		{

			if(!x.equals(ParentID))

			{

				driver.switchTo().window(x);//navigated to child browser and do the actions

				String childtitle = driver.getTitle();

				System.out.println("childID: "+childtitle);

			}
		}

		//now return to parent window

		driver.switchTo().window(ParentID);


		
		







	}
}
