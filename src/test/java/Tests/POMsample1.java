package Tests;

import java.lang.reflect.Constructor;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class POMsample1 {
    //declaration ---we use @FindBy

	@FindBy(id="username")
	private WebElement un;


	@FindBy(id="password")
	private WebElement pwd;

	@FindBy(id="submit")
	private WebElement sub;

	//Initialization-we use constructor

	public Constructor(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
    }

	//utilization--we create methods for all webelements

	public void  username()

	{
		un.sendKeys("admin@1234");
	}

	public void password()
	{

		pwd.sendKeys("1234");
	}

	public void submit()
	{
		sub.click();
	}







}
