package firstClass;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Practice {

	public static void main(String[] args) throws Exception {
		
		String url="https://www.facebook.com";
		WebDriver driver=new EdgeDriver();
		
		driver.get(url);
		
		
		
		WebElement email=driver.findElement(By.name("email"));
		email.click();
		email.sendKeys("akashku@gmail.com");
		
		Thread.sleep(3000);
		
		
		WebElement password=driver.findElement(By.id("pass"));
		password.click();
		password.sendKeys("987654321");
		
		Thread.sleep(3000);
		
		
		WebElement eye=driver.findElement(By.id("u_0_4_5J"));
		eye.click();
		Thread.sleep(3000);
		
		
		
		WebElement login=driver.findElement(By.name("login"));
		
		login.click();
		
		Thread.sleep(3000);
	

		
		
		
		
		
		
		

	}

}
