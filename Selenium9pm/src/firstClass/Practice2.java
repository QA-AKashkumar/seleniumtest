package firstClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Practice2 {

	public static void main(String[] args) throws Exception {
		
		
		String url="https://www.snaffle.com.au/";
		
		WebDriver driver= new EdgeDriver();
		
		driver.get(url);
		Thread.sleep(3000);
		
		//WebElement remove=driver.findElement(By.xpath("//body[@class='nav-is-closed without-announcement search-visible hover-on om-effect-overlay']"));
		////body[@class='nav-is-closed without-announcement search-visible hover-on om-effect-overlay']

		//remove.click();
		
		WebElement viewproduct=driver.findElement(By.xpath("//span[text()='View Product']"));
		viewproduct.click();
		
		WebElement cart=driver.findElement(By.xpath("//span[text()='Add to cart']"));
		cart.click();
		
		
		
		
	}

}
