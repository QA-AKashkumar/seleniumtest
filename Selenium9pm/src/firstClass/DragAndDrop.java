package firstClass;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;


public class DragAndDrop {

	public static void main(String[] args) throws InterruptedException {
		
	/*	String url="https://demo.automationtesting.in/Static.html";
		
		WebDriver driver=new EdgeDriver();
		driver.get(url);
		
		driver.manage().window().maximize();
		
		WebElement drag=driver.findElement(By.xpath("//img[@id='node']"));
		WebElement drop=driver.findElement(By.xpath("//div[@id='droparea']"));
		
		
		
		Actions act=new Actions(driver);
		act.dragAndDrop(drag, drop).perform();
		
		WebElement drag2=driver.findElement(By.xpath("//img[@id='angular']"));
		WebElement drop2=driver.findElement(By.xpath("//div[@id='droparea']"));
		
		
		Actions act1=new Actions(driver);
		act1.dragAndDrop(drag2, drop2).perform();*/
		
		
String url="https://testautomationpractice.blogspot.com/";
		
		WebDriver driver=new EdgeDriver();
		driver.get(url);
		
		driver.manage().window().maximize();
		
		WebElement target=driver.findElement(By.xpath("//div[@id='draggable']"));
		WebElement droparea=driver.findElement(By.xpath("//div[@id='droppable']"));
		
		
		WebElement name=driver.findElement(By.xpath("//input[@id='name']"));
		name.sendKeys("AKASH KUMAR");
		Thread.sleep(3000);
		
		WebElement email=driver.findElement(By.xpath("//input[@id='email']"));
		email.sendKeys("akaku56778@gmail.com");
		Thread.sleep(3000);
		
		WebElement number=driver.findElement(By.xpath("//input[@id='phone']"));
		number.sendKeys("9655456789");
		
		WebElement address=driver.findElement(By.xpath("//textarea[@id='textarea']"));
		address.sendKeys("MATHURA");
		Thread.sleep(3000);
		

		
		WebElement gender=driver.findElement(By.cssSelector("#male"));
		gender.click();
		
		//for(int i=1; i<=8; i++) {
			//List<WebElement> days=driver.findElements(By.cssSelector("#sunday"));
	//	for(int i=1; i<=8; i++) {
		List<WebElement> days=driver.findElements(By.xpath("//label[@class='form-check-label']"));
		//for(int i=0; i<=8; i++) {
		int count=0;
		for(WebElement day:days) {
			day.click();
	//	 if(i<days.size()) {
		//	 days.get(i).click();
			 
			 Thread.sleep(2000);
		 }
		
		//}
		
		WebElement dropdown=driver.findElement(By.cssSelector("select[id^='country']"));
			Select sel=new Select(dropdown);
			sel.selectByIndex(9);
			
			Thread.sleep(3000);
			
			WebElement color=driver.findElement(By.xpath("//select[@id='colors']"));
			Select selc=new Select(color);
			selc.selectByIndex(2);
			
			WebElement singlefile=driver.findElement(By.cssSelector("input[id^='singleFileInput']"));
			singlefile.sendKeys("C:/Users/hp/Downloads/EAadhaar_2906040490052420210809112912_10092025115449.pdf");
			
			WebElement multiplefile=driver.findElement(By.cssSelector("input[id^='multipleFilesInput']"));
			multiplefile.sendKeys("C:/Users/hp/Downloads/EAadhaar_2906040490052420210809112912_10092025115449.pdf\nC:/Users/hp/Downloads/avast_secure_browser_setup.exe");
		
		
		
		
		
		
	//	Actions act=new Actions(driver);
		//act.dragAndDrop(target, droparea).perform();
		
	}	
}
