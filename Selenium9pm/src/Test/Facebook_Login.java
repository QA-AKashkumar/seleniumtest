package Test;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;


public class Facebook_Login {

	public static void main(String[] args) throws Exception {
		
		
		String url="https://www.facebook.com/";
		
		WebDriver driver= new EdgeDriver();
		driver.get(url);
		
		Thread.sleep(3000);
		driver.manage().window().maximize();
		
		
		WebElement email=driver.findElement(By.xpath("//input[@id='email']"));
		email.sendKeys("akashku6789");
		Thread.sleep(3000);
		
		WebElement password=driver.findElement(By.xpath("//input[@id='pass']"));
		password.sendKeys("637383392929");
		Thread.sleep(3000);
		
		WebElement log=driver.findElement(By.xpath("//button[@name='login']"));
		log.click();
		

		

		
		

	}

}
