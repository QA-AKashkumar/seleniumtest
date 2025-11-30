package Test;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class ShadowRoot {

	public static void main(String[] args) throws InterruptedException {

	    String url="https://www.airindia.com";
		

		WebDriver driver= new EdgeDriver();
		driver.get(url);
		
		Thread.sleep(3000);
		driver.manage().window().maximize();
		

	WebElement accept=driver.findElement(By.xpath("//button[text()='Accept All']"));
	accept.click();
	
	JavascriptExecutor jse=(JavascriptExecutor) driver;
	
	
	//String path="return document.querySelector(\"#ai-booking-widget > ai-tab-group > ai-tab:nth-child(1) > ai-search-flight > slot-fb > div.ai-search-flight-wrapper > div:nth-child(1) > div > div > ai-radio-group\").shadowRoot.querySelector(\"div > div:nth-child(1) > label\")";
	WebElement parent=driver.findElement(By.xpath("//ai-radio-group[@class='hydrated']"));
	WebElement oneway =parent.getShadowRoot().findElement(By.cssSelector("#radio0"));
	
    oneway.click();
	
	
	oneway.click();
	
	Thread.sleep(3000);

	
	

	}

}
