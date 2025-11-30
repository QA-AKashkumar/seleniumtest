package firstClass;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;


public class CssConcept {

	public static void main(String[] args) throws Exception {
		
		
		String url= "https:/www.amazon.in/";
		
		WebDriver driver=new EdgeDriver();
		driver.get(url);
		
		driver.manage().window().maximize();
		
		WebElement search=driver.findElement(By.cssSelector("input[id^='twotab']"));
		search.sendKeys("shoes");
		Thread.sleep(3000);

	}

}
