package Test;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Grotech {

	public static void main(String[] args) throws Exception {
		

        String url="https://grotechminds.com/automate-me/";
		
		WebDriver driver= new EdgeDriver();
		driver.get(url);
		
		Thread.sleep(3000);
		driver.manage().window().maximize();
		
	//	WebElement closed=driver.findElement(By.xpath("//div[@id='chat-bot-message-close']"));
		//closed.click();
		
		WebElement hover=driver.findElement(By.xpath("(//div[@class='elementor-flip-box__layer__overlay'])[1]"));
	//	List<WebElement> hover=driver.findElements(By.xpath("(//div[@class='elementor-flip-box__layer__overlay']"));
		
		
		Thread.sleep(6000);
		
		Actions actions = new Actions(driver);
		actions.click((WebElement) hover).perform();
		
		
					
	
				
		//List<WebElement> select=driver.findElements(By.xpath("(//a[@class='elementor-flip-box__button elementor-button elementor-size-sm']"));
		WebElement select=driver.findElement(By.xpath("(//a[@class='elementor-flip-box__button elementor-button elementor-size-sm'])[5]"));
		
		Actions act =new Actions(driver);
		act.moveToElement(select).perform();
    	 select.click();
		
	//	Actions act = new Actions(driver);
		//act.click( select).perform();
		// select.click();
	//	  Thread.sleep(5000);
		
		Set<String> clickcart=driver.getWindowHandles();
		Iterator<String> switchwnd=clickcart.iterator();
		String parent=switchwnd.next();
		String child=switchwnd.next();
		driver.switchTo().window(child);
		
		Thread.sleep(3000);
		
	WebElement close=driver.findElement(By.xpath("//div[@id='chat-bot-message-close']"));
		close.click();
	//	WebElement check=driver.findElement(By.xpath("//div[@class='sb']//label[.=' CheckBox1 ']"));
		List<WebElement> check=driver.findElements(By.xpath("//input[@id='vehicle2']"));
	//	int count=1;
		for(WebElement checked:check) {
			//if (count==4 || count==8) {
			checked.click();
			Thread.sleep(3000);
		
				
			//}
			//count++;
			
				 		
				
			}
			

	

		
	/*	WebElement firstname=driver.findElement(By.xpath("//input[@name='fname']"));
		firstname.click();
		firstname.sendKeys("AKASH");
		Thread.sleep(3000);
		
		WebElement close=driver.findElement(By.xpath("//div[@id='chat-bot-message-close']"));
		close.click();
		Thread.sleep(3000);
		
		
		
		WebElement lastname=driver.findElement(By.xpath("//input[@placeholder='Last Name']"));
		lastname.click();
		lastname.sendKeys("KUMAR");
		Thread.sleep(3000);
		
		WebElement email=driver.findElement(By.xpath("//input[@id='email']"));
		email.click();
		email.sendKeys("akashkumar4678@");
		Thread.sleep(3000);
		
		
		WebElement passw=driver.findElement(By.xpath("//input[@id='password']"));
		passw.click();
		passw.sendKeys("828292929");
		Thread.sleep(3000);
		
		WebElement gender=driver.findElement(By.xpath("//input[@id='male']"));
		gender.click();
		Thread.sleep(3000);
		
		/*WebElement skill=driver.findElement(By.xpath("//span[@title='Select a Skill']"));
		skill.click();
		Thread.sleep(3000);
		
		
		WebElement search=driver.findElement(By.xpath("//input[@class='select2-search__field']"));
		search.click();
		search.sendKeys("technical skills");
		search.click();
		Thread.sleep(3000);
		
		
		
		WebElement presaddr=driver.findElement(By.xpath("//textarea[@id='Present-Address']"));
		presaddr.click();
		presaddr.sendKeys("VILL-RADOI, POST-BISAWAR, DIST-MATHURA");
		Thread.sleep(3000);
		
		WebElement permaddr=driver.findElement(By.xpath("//textarea[@id='Permanent-Address']"));
		permaddr.click();
		permaddr.sendKeys("SAME AS PRESENT ADDRESS");
		Thread.sleep(3000);
		
		WebElement pin=driver.findElement(By.xpath("//input[@id='Pincode']"));
		pin.click();
		pin.sendKeys("281302");
		Thread.sleep(3000);*/
		


	
		
	
		
	
		
		Thread.sleep(3000);
		
		
		
		
		
		//WebElement firstname=driver.findElement(By.xpath("//input[@id='fname']"));
		//firstname.sendKeys("Akash");
		//select1.click();*/

			
	
		
		
	//	WebElement auto=driver.findElement(By.xpath("//a[text()='Automate me']"));
		//auto.click();		

		
	//	https://grotechminds.com/is-selected/
	
		

	}

	}
