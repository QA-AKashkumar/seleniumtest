package Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Iframe {

	public static void main(String[] args) throws Exception {
		
		
		  String url="https://netbanking.hdfcbank.com/netbanking/";
			
			WebDriver driver= new EdgeDriver();
			
			driver.get(url);
			
			Thread.sleep(3000);
			driver.manage().window().maximize();
			
		WebElement frameswitch=driver.findElement(By.xpath("//frame[@name='login_page']"));
		driver.switchTo().frame(frameswitch);
			
			
			WebElement filldetails=driver.findElement(By.xpath("//input[@name='fldLoginUserId']"));
			filldetails.sendKeys("akash37889@");
			
			WebElement cont=driver.findElement(By.xpath("//a[text()='CONTINUE']"));
			cont.click();

			
			



	}

}
