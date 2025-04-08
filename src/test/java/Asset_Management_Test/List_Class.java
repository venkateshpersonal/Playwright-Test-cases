package Asset_Management_Test;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class List_Class  implements ITestListener{
	
	
    private static WebDriver driver;


	

	@Override
	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
		
		System.out.println("Failure");
//		//screenshot script
//		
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
//		 File dst = new File("Screenshotq.png");
//		 
//		 try {
//		 FileHandler.copy(Src, dst);
//		 }
//		 catch (Exception e) {
//			// TODO: handle exception
//			 
//			 e.printStackTrace();
		}
	

	

	
	
	




	@Override
	public void onTestStart(ITestResult result) {
		// TODO Auto-generated method stub
		
		System.out.println("started");
		
	}




	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		
		System.out.println("success");

		
	}




	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		
		System.out.println("skipped");

		
	}




	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		
	}




	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		
	}




	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		
		System.out.println("finished");

		
	}
	

}
