package testNg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


//public class  DataProvide extends Array {
	public class  DataProvide extends Dataset2 {
		
	
	WebDriver driver;

	@Parameters({"browserName","Url"})
	@BeforeTest
	public void openBrowser(String browser,String Url) throws Exception {
	 
		
		if(browser.equals("chrome")) {
			 driver= new ChromeDriver();
			driver.manage().window().maximize();
		    driver.get(Url);
	 
			
		}else if(browser.equals("edge")) {
			
			 driver= new EdgeDriver();
				driver.manage().window().maximize();
			    driver.get(Url);
	 
			
		}else if(browser.equals("firefox")) {
			
			 driver= new FirefoxDriver();
				driver.manage().window().maximize();
				driver.get(Url);
			
		}else {
			
			throw new Exception("check your connection");
		}
			
	}
	

	@Test(dataProvider="credentialsExcel")
//	@Test(dataProvider="array")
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
//	driver.findElement(By.xpath("//button[@id='loginbutton']")).click();
	//Thread.sleep(3000);	
		
	}
		@DataProvider(name="logincreds")
		public Object[][]  dataSet() {

			Object[][] data=new Object[4][2];
			data[0][0]="akash@gmail.com";
			data[0][1]="password";
			
			data[1][0]="akash1@gmail.com";
			data[1][1]="password1";
			
			data[2][0]="akash2@gmail.com";
			data[2][1]="password2";
			
			data[3][0]="akash3@gmail.com";
			data[3][1]="password3";



			
			return data;
		}

}

	
		/*	WebDriver driver;

	@Parameters({"browserName","Url"})
	@Test
	public void openBrowser(String browser,String Url) throws Exception {
	 
		
		if(browser.equals("chrome")) {
			 driver= new ChromeDriver();
			driver.manage().window().maximize();
		    driver.get(Url);
	 
			
		}else if(browser.equals("edge")) {
			
			 driver= new EdgeDriver();
				driver.manage().window().maximize();
			    driver.get(Url);
	 
			
		}else if(browser.equals("firefox")) {
			
			 driver= new FirefoxDriver();
				driver.manage().window().maximize();
				driver.get(Url);
			
		}else {
			
			throw new Exception("check your connection");
		}
			
		}
	
	
	@Test(dataProvider="loginCreds")
	public void loginFacebook(String emailid,String password) throws Exception {
		
	WebElement id=driver.findElement(By.cssSelector("#email"));
	id.sendKeys(emailid);
		Thread.sleep(3000);
	WebElement password1=driver.findElement(By.cssSelector("#pass"));
	password1.sendKeys(password);
		Thread.sleep(3000);
		password1.sendKeys(Keys.ENTER);
//	driver.findElement(By.xpath("//button[@id='loginbutton']")).click();
	//Thread.sleep(3000);	
	
	}	
	/*@Test(dataProvider="searchproduct")
	public void searchproductk(String emailid,String password) throws Exception {
		
	WebElement id=driver.findElement(By.cssSelector("#email"));
	id.sendKeys(emailid);
		Thread.sleep(3000);
	WebElement password1=driver.findElement(By.cssSelector("#pass"));
	password1.sendKeys(password);
		Thread.sleep(3000);
		password1.sendKeys(Keys.ENTER);	
	}*/
	
	/*@DataProvider(name="loginCreds")
	public Object[][]  dataSet() {

		Object[][] data=new Object[4][2];
		data[0][0]="akash@gmail.com";
		data[0][1]="password";
		
		data[1][0]="akash1@gmail.com";
		data[1][1]="password1";
		
		data[2][0]="akash2@gmail.com";
		data[2][1]="password2";
		
		data[3][0]="akash3@gmail.com";
		data[3][1]="password3";



		
		return data;
	}*/


