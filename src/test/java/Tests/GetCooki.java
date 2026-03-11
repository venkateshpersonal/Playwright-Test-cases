package Tests;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class GetCooki {
	
	@Test
	public void main()
	{
		
		WebDriverManager.firefoxdriver().setup();
        FirefoxDriver driver = new FirefoxDriver();

	}

}
