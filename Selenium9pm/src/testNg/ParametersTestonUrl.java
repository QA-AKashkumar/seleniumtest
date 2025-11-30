package testNg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParametersTestonUrl {

WebDriver driver;

@Parameters({"browserName","Url"})
@BeforeTest
public void openBrowser(String browser,String Url) throws Exception {
 
	
	if(browser.equals("chrome")) {
		 driver= new ChromeDriver();
		driver.manage().window().maximize();
	    driver.get("https://www.amazon.in/");
 
		
	}else if(browser.equals("edge")) {
		
		 driver= new EdgeDriver();
			driver.manage().window().maximize();
		    driver.get("https://www.amazon.in/");
 
		
	}else if(browser.equals("firefox")) {
		
		 driver= new FirefoxDriver();
			driver.manage().window().maximize();
			driver.get("https://www.amazon.in/");
		
	}else {
		
		throw new Exception("please check your browser");
	}
}

@Test(dataProvider="credentialsExcel")
public void loginFacebook(String emailid,String password) throws Exception {
	
WebElement id=driver.findElement(By.cssSelector("#email"));
id.clear();
id.sendKeys(emailid);
	Thread.sleep(3000);
WebElement password1=driver.findElement(By.cssSelector("#pass"));
id.clear();
password1.sendKeys(password);
	Thread.sleep(3000);
	password1.sendKeys(Keys.ENTER);
	
}
 


