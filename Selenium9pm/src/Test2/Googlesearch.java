package Test2;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.chrome.ChromeDriver;




public class Googlesearch {

	public static void main(String[] args) throws Exception {
		
		WebDriver driver=new ChromeDriver();
		String url="https://www.google.com/";
		
		driver.get(url);
		
		Thread.sleep(3000);
		
		WebElement search=driver.findElement(By.cssSelector(".gLFyf"));
		search.sendKeys("mobile phones");
		search.sendKeys(Keys.ENTER);

	}

}
