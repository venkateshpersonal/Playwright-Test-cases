package Tests;

import org.testng.annotations.Test;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

public class GetCookies {

    @Test
    public void getCookiesTest() {

        WebDriverManager.firefoxdriver().setup();
        FirefoxDriver driver = new FirefoxDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

        driver.get("https://qa.ifaclick.com/login");
        driver.findElementById("email").sendKeys("venkatesh.prasad@techcanopy.com");
        driver.findElementById("password").sendKeys("Manuvenky7#");
        driver.findElementByXPath("//button[@type='submit']").click();

        Set<Cookie> cookies = driver.manage().getCookies();
        System.out.println("cookies count: " + cookies.size());

        for (Cookie x : cookies) {
            System.out.println(x);
        }

        driver.quit();
    }
}
