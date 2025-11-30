package testNg;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.Test;

public class Listenerscpt implements ITestListener{
	
	/*WebDriver driver;
	@Test
	
	public  void openBrowser() {
		driver=new EdgeDriver();
		driver.get("https://www.amazon.in");
		
	}*/

	@Override
	public void onTestSuccess(ITestResult result) {
		
		ITestListener.super.onTestSuccess(result);
		TakesScreenshot scr=(TakesScreenshot) WebDriverInitialization.driver;
	    File source=	scr.getScreenshotAs(OutputType.FILE);
	    File destination =new File("C:\\Users\\hp\\eclipse-workspace\\Selenium9pm\\Screenshot\\pass"+result.getClass()+".png");
		try {
			FileHandler.copy(source, destination)	;
		} catch (IOException e) {
			
			e.printStackTrace();
		}	
	}
	@Override
	public void onTestFailure(ITestResult result) {
		
		ITestListener.super.onTestFailure(result);
		
		ITestListener.super.onTestSuccess(result);
		TakesScreenshot scr=(TakesScreenshot) WebDriverInitialization.driver;
	    File source=	scr.getScreenshotAs(OutputType.FILE);
	    File destination =new File("C:\\Users\\hp\\eclipse-workspace\\Selenium9pm\\Screenshot\\fail"+result.getClass()+".png");
		try {
			FileHandler.copy(source, destination)	;
		} catch (IOException e) {
			
			e.printStackTrace();
		}			

	}
	
}
	

