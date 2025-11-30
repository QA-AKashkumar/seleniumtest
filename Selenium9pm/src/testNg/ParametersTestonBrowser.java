package testNg;

import org.openqa.selenium.chrome.ChromeDriver;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;



public class ParametersTestonBrowser {
	
	
	
	//open browser with the help of testng.xml
	WebDriver driver;
 
	@Parameters("browserName")
	@Test
	public void openBrowser(String browser) throws Exception {
	 
		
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
		
	}
	 