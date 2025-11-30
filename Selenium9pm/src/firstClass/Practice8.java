package firstClass;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Practice8 {
	
public static void main(String[] args) throws Exception {
		
		
		
		
		String url="https://www.flipkart.com/";
		
		WebDriver driver= new EdgeDriver();
		
		driver.get(url);
		
		Thread.sleep(3000);
		
		
		WebElement search=driver.findElement(By.xpath("//input[@type='text']"));
		search.click();
	    search.sendKeys("laptops");
		search.sendKeys((Keys.ENTER));
	    Thread.sleep(3000);
	    
	   WebElement image=driver.findElement(By.xpath("//img[@class='DByuf4']"));
		image.click();
	    Thread.sleep(3000);
	    
	    
	    Set<String> clickcart=driver.getWindowHandles();
		Iterator<String> switchwnd=clickcart.iterator();
		String parent=switchwnd.next();
		String child=switchwnd.next();
		driver.switchTo().window(child);
  	   
	    
	
    
	    
	    WebElement cart=driver.findElement(By.xpath("//button[@class='QqFHMw vslbG+ In9uk2']"));
	  		cart.click();
	  	   Thread.sleep(3000);
	  	   
	  	
	    
	   // WebElement addcart=driver.findElement(By.xpath("//button[@class='QqFHMw vslbG+ In9uk2']"));
	  	//	addcart.click();
	  	  //  Thread.sleep(3000);
	    
}

}
