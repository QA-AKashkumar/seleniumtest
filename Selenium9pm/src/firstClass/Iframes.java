package firstClass;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;



public class Iframes {

	public static void main(String[] args) throws InterruptedException {
		
		
		String url=("https://netbanking.hdfcbank.com/netbanking/");
		
		WebDriver driver=new EdgeDriver();
		driver.get(url);
		Thread.sleep(3000);
		driver.manage().window().maximize();
		
		WebElement switc=driver.findElement(By.xpath("//frame[@name='login_page']"));
		driver.switchTo().frame(switc);
		Thread.sleep(3000);

		
		WebElement fill=driver.findElement(By.xpath("//input[@type='text']"));
		fill.click();
		fill.sendKeys("akashkumar@gmail");

	}

}
