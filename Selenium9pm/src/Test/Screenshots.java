package Test;



import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshots {

	public static void main(String[] args) throws InterruptedException, Exception {
		
		
		
	    String url="https://www.google.com/";
			
			WebDriver driver= new EdgeDriver();
			
			driver.get(url);
			
			Thread.sleep(3000);
			driver.manage().window().maximize();
			
			Date d1=new Date();
			Date d2= new Date(d1.getTime());
			
			System.out.println(d2);
			
			
			String date=d2.toString();
			String formatedDate=date.replace(":", " ");
			
			
			TakesScreenshot sc= (TakesScreenshot)driver;
			
		File scr=sc.getScreenshotAs(OutputType.FILE);
		
	   // File destination  =new File("C:\\Users\\hp\\eclipse-workspace\\Selenium9pm\\src\\Test\\SCR2"+Math.random()+".png")
		File destination= new File("C:\\Users\\hp\\eclipse-workspace\\Selenium9pm\\src\\screen\\"+formatedDate+".png");
		
	    
	   // File destination  =new File("C:\\Users\\hp\\eclipse-workspace\\Selenium9pm\\src\\Test\\SCR2"+formatedDate+" "+(new Screenshots().getClass())+".png");
	    
	    
	    FileHandler.copy(scr, destination);
	    
	    

			
			

	}

}
