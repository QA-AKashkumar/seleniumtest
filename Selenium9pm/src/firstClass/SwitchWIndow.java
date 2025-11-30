package firstClass;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class SwitchWIndow {
 
	public static void main(String[] args) throws Exception {
		
		
		
		
		
		
		
        String url="https://www.amazon.in/";
		
		WebDriver driver= new EdgeDriver();
		
		driver.get(url);
		
		Thread.sleep(3000);
		
		driver.manage().window().maximize();
		
		
		WebElement search=driver.findElement(By.xpath("//input[@type='text']"));
		search.click();
	    search.sendKeys("shoes");
		search.sendKeys((Keys.ENTER));
		Thread.sleep(3000);
		
		
		WebElement imageclick=driver.findElement(By.xpath("//div[@class='a-section aok-relative s-image-tall-aspect']//img[@class='s-image']"));
		imageclick.click();
		Thread.sleep(3000);
		
		Set<String> clickcart=driver.getWindowHandles();
		Iterator<String> switchwnd=clickcart.iterator();
		String parent=switchwnd.next();
		String child=switchwnd.next();
		driver.switchTo().window(child);
		
		WebElement addtocart=driver.findElement(By.xpath("//input[@id='add-to-cart-button']"));
		addtocart.click();
		Thread.sleep(3000);
		
		
		WebElement gotocart=driver.findElement(By.xpath("//span[@class='nav-cart-count nav-cart-1 nav-progressive-attribute nav-progressive-content']"));
		gotocart.click();
		Thread.sleep(3000);
		
		WebElement pay=driver.findElement(By.xpath("//input[@name='proceedToRetailCheckout']"));
		pay.click();
		Thread.sleep(3000);
		
		

		
		



	}

}
