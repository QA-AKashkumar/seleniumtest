package firstClass;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class OpenBrowser {
	
	public static void main (String[] args) throws Exception   {
		
		//String url="https://www.flipkart.com";
		//WebDriver driver=new ChromeDriver();
		//WebDriver driver=new EdgeDriver();
		
		
		//driver.get(url);
		//System.out.println(driver.getCurrentUrl());
		//driver.close();
		//driver.getWindowHandle();
		//System.out.println(driver.getWindowHandle());
	    WebDriver driver=new EdgeDriver();
		//String url="https://www.flipkart.com";
		String url="https://www.google.com";
		driver.get(url);
		System.out.println(driver.getCurrentUrl());
	    driver.getTitle();
	    System.out.println(driver.getTitle());
	 //   driver.close();
	  //  driver.getWindowHandle();
	   //l System.out.println(driver.getWindowHandle());
	    
	    System.out.println(driver.getWindowHandles());
	    Thread.sleep(3000);
	    
	    
	    WebElement search = driver.findElement(By.id("APjFqb"));
	    
	    search.click();
	    search.sendKeys("hello kaisan  ba");
	    search.sendKeys((Keys.ARROW_DOWN));
	    Thread.sleep(3000);
	    
	    search.sendKeys((Keys.ARROW_DOWN));
	    Thread.sleep(3000);
	    search.sendKeys((Keys.ARROW_DOWN));
	    Thread.sleep(3000);
	    search.sendKeys((Keys.ARROW_DOWN));
	    Thread.sleep(3000);
	    
	    search.sendKeys((Keys.BACK_SPACE));
	    Thread.sleep(3000);
	    search.sendKeys((Keys.BACK_SPACE));
	    Thread.sleep(3000);
	    search.sendKeys((Keys.BACK_SPACE));
	    Thread.sleep(3000);
	    search.sendKeys((Keys.BACK_SPACE));
	    Thread.sleep(3000);
	    search.sendKeys((Keys.BACK_SPACE));
	    Thread.sleep(3000);
	    search.sendKeys((Keys.BACK_SPACE));
	    Thread.sleep(3000);
	    
	
	    
	    //String url="https://www.amazon.in";
		
		//WebDriver driver=new EdgeDriver();
		
		
		//driver.get(url);
		//WebElement search = driver.findElement(By.id("twotabsearchtextbox"));

		
		//search.click();
	    //search.sendKeys("shoes");
	  //  search.sendKeys((Keys.ENTER));
	   
	    	
		}
		}
 
 
 
		

