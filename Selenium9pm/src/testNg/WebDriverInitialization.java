package testNg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(value= {testNg.Listenerscpt.class})

public class WebDriverInitialization {
	
	 String browser;
	
	 static WebDriver driver;
	 
	 public void WebDriverinti(String browser) throws Exception{
		 
		 if(browser.equals("chrome")) {
			 driver= new ChromeDriver();
			driver.manage().window().maximize();
		
	 
			
		}else if(browser.equals("edge")) {
			
			 driver= new EdgeDriver();
				driver.manage().window().maximize();
			
	 
			
		}else if(browser.equals("firefox")) {
			
			 driver= new FirefoxDriver();
				driver.manage().window().maximize();
				
			
		}else {
			
			throw new Exception("please check your browser");
		}
	}
	 
	 @Test
	 public void pass () throws Exception{
		 
		 WebDriverinti("edge");
		 driver.get("https://www.faacebook.com");
		 Assert.assertEquals(true, true);
		 
	 }
	 
	 @Test
	 public void failed () throws Exception{
		 
		 WebDriverinti("edge");
		 driver.get("https://www.faacebook.com");
		 Assert.assertEquals(false, true);
		 
	 }

		 
	 }
	
	

