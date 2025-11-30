package Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class  Amazon_login {

	public static void main(String[] args) throws InterruptedException {
		
		
String url="https://www.amazon.in/";
		
		WebDriver driver= new EdgeDriver();
		driver.get(url);
		
		Thread.sleep(3000);
		driver.manage().window().maximize();
		
		
		WebElement hover=driver.findElement(By.xpath("//span[contains(text(),'Account & List')]"));
		
		Actions act=new Actions(driver);
		
		act.moveToElement(hover).perform();
		
		Thread.sleep(3000);
		
		WebElement sign=driver.findElement(By.xpath("//span[text()='Sign in']"));
		sign.click();	
		Thread.sleep(3000);

		
		WebElement email=driver.findElement(By.xpath("//input[@id='ap_email_login']"));
		email.sendKeys("akashkumar5767@");
		Thread.sleep(3000);
		
		WebElement conti=driver.findElement(By.xpath("//input[@class='a-button-input']"));
		conti.click();
		
		

		
				
		

	}

}
