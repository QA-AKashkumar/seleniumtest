package Test;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Goldprice {

	public static void main(String[] args) throws Exception {
		
		
		String url="https://www.google.com/";
		
		WebDriver driver= new EdgeDriver();
		
		driver.get(url);
		
		Thread.sleep(3000);
		
		WebElement search=driver.findElement(By.xpath("//textarea[@id='APjFqb']"));
		search.sendKeys("gold price today");
		search.sendKeys((Keys.ENTER));

	}

}
