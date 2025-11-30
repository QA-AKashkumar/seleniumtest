package firstClass;



import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Javascript {

	public static void main(String[] args) throws Exception {
        String url="https://www.amazon.in/";
		
		WebDriver driver= new EdgeDriver();
		driver.get(url);
		
		Thread.sleep(3000);
		driver.manage().window().maximize();
		

	//WebElement search=driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
		
//	JavascriptExecutor jse=(JavascriptExecutor) driver;
//	jse.executeScript("arguments[0].value='laptops'", search);
	
//	search.sendKeys(Keys.ENTER);
	
	//search.sendKeys(Keys.ENTER);

		
		
		
		
			WebElement supply=driver.findElement(By.xpath("//a[text()='Supply to Amazon']"));
			//supply.click();
			
			
	/*Dimension dimen=supply.getSize();
	int h=dimen.getHeight();
	int w=dimen.getWidth();
	System.out.println(h);
	System.out.println(w);*/
			
		/*	Point locate=supply.getLocation();
			
			int x=locate.getX();
			int y=locate.getY();
			System.out.println(x);
			System.out.println(y);
			
			
			
			JavascriptExecutor jse=(JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy("+x+","+y+")");
				Thread.sleep(4000);
			jse.executeScript("window.scrollBy("+x+","+(-y)+")");*/
			
			
			JavascriptExecutor jse=(JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(658,0)");
				Thread.sleep(4000);
		jse.executeScript("window.scrollBy(-658,0)");


			
		//	driver.close();
		

	}

}
