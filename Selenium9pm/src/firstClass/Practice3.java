package firstClass;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;


public class Practice3 {

	public static void main(String[] args) {
		
		String url="https://www.amazon.com/";
		
		WebDriver driver=new EdgeDriver();
		
		driver.get(url);
		
		WebElement search=driver.findElement(By.xpath("//input[@type='text']"));
		
		search.click();
		search.sendKeys("phones");
		search.sendKeys((Keys.ENTER));
		
		WebElement addcart=driver.findElement(By.xpath("//button[@name='submit.addToCart']"));
		
		addcart.click();
		
		WebElement gocart=driver.findElement(By.xpath("//span[@id='nav-cart-count']"));
		
		gocart.click();
		
	WebElement checkout=driver.findElement(By.xpath("//input[@name='proceedToRetailCheckout']"));
	
	checkout.click();
		
		
		
		

	}

}
