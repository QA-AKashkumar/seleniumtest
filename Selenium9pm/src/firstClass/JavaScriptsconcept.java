package firstClass;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class JavaScriptsconcept {

	public static void main(String[] args) throws Exception {
	
	    String url="https://www.testkru.com/Elements/TextFields";
		

		WebDriver driver= new EdgeDriver();
		driver.get(url);
		
		Thread.sleep(3000);
		driver.manage().window().maximize();
		

	WebElement disable=driver.findElement(By.xpath("//input[@id='disabledField']"));
	disable.click();
	JavascriptExecutor jse=(JavascriptExecutor) driver;
	jse.executeScript("arguments[0].removeAttribute('disabled')", disable);
	Thread.sleep(3000);
	disable.sendKeys("values entered");
	Thread.sleep(5000);

	}

}
