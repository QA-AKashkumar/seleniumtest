package Test2;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.io.FileHandler;


public class Screenshot {

	public static void main(String[] args) throws Exception {
		
		
		 String url="https://www.amazon.in/";
			
			WebDriver driver= new EdgeDriver();
			
			driver.get(url);
			
			Thread.sleep(3000);
			driver.manage().window().maximize();
			
			Date d1=new Date();
			System.out.println(d1.getTime());
			Date d2= new Date(d1.getTime());		
			System.out.println(d2);
			
			String date=d2.toString();
			String formatedDate=date.replace(":", " ");
			
			String month=date.substring(4, 7);
			String getDate=date.substring(8, 10);
			String hour=date.substring(11, 13);
			String minute=date.substring(14, 16);
			String sec=date.substring(17, 19);				
					
			
			
		TakesScreenshot sc= (TakesScreenshot)driver;
			File src=sc.getScreenshotAs(OutputType.FILE);
			
			File destination= new File("C:\\Users\\hp\\eclipse-workspace\\Selenium9pm\\src\\Test2\\screenshots2\\"+(new Screenshot().getClass())+".png");
			
		//	File destination= new File("C:\\Users\\hp\\eclipse-workspace\\Selenium9pm\\src\\Test2\\screenshots2\\"+month.concat(getDate).concat(hour).concat(minute).concat(sec)+".png");

	//	File destination= new File("C:\\Users\\hp\\eclipse-workspace\\Selenium9pm\\src\\Test2\\screenshots2\\"+Math.random()+".png");
		FileHandler.copy(src, destination);
		
		

	}

}
