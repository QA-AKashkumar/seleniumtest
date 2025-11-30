package Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class AmazonBestSellers {

	public static void main(String[] args) throws Exception {
	
		
        String url="https://www.amazon.in/";
		
		WebDriver driver= new EdgeDriver();
		driver.get(url);
		
		Thread.sleep(3000);
		driver.manage().window().maximize();
		
		
		WebElement best=driver.findElement(By.linkText(""));
		best.click();		

	}

}
