package Test;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import java.util.Iterator;

public class WindowSwitching {

	public static void main(String[] args) throws Exception {
		
		
		   String url="https://www.flipkart.com/";
			
					WebDriver driver= new EdgeDriver();
					
					driver.get(url);
					
					Thread.sleep(3000);
					driver.manage().window().maximize();
					
					WebElement search=driver.findElement(By.xpath("//input[@type='text']"));
					search.sendKeys("phones");
					search.sendKeys(Keys.ENTER);
					
					WebElement image=driver.findElement(By.xpath("//div[@class='KzDlHZ']"));
					image.click();
					

					Set<String> clickcart=driver.getWindowHandles();
					Iterator<String> switchwnd=clickcart.iterator();
					String parent=switchwnd.next();
					String child=switchwnd.next();
					driver.switchTo().window(child);
												
					
					WebElement addcart=driver.findElement(By.xpath("//button[@class='QqFHMw vslbG+ In9uk2']"));
					addcart.click();
					
				
					


	}

}
