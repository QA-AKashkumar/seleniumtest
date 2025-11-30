package Test2;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Scrolling {

	public static void main(String[] args) throws Exception {
		
		 String url="https://www.amazon.in/";
			
			WebDriver driver= new EdgeDriver();
			driver.get(url);
			
			Thread.sleep(3000);
			driver.manage().window().maximize();
			
			
			WebElement audi=driver.findElement(By.xpath("//h5[text()='Audible']"));
		//	audi.click();
			
			Point locate=audi.getLocation();
			
			int x=locate.getX();
			int y=locate.getY();
			
			JavascriptExecutor jse=(JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy("+x+", "+y+")");
			Thread.sleep(3000);
			jse.executeScript("window.scrollBy("+x+", "+(-y)+")");

			
			
			
			


	}

}
