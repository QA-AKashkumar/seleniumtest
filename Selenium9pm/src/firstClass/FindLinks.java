package firstClass;

import java.net.URLConnection;
import java.util.List;

import javax.net.ssl.HttpsURLConnection;
import javax.print.DocFlavor.URL;

import org.bouncycastle.oer.its.etsi102941.Url;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class FindLinks {

	public static void main(String[] args) throws Exception {
		
		String url="https://www.amazon.in/";
		

		WebDriver driver= new EdgeDriver();
		driver.get(url);
		
		Thread.sleep(3000);
		driver.manage().window().maximize();
		

	List<WebElement> link=driver.findElements(By.tagName("a"));
	
	int linkCount=link.size();
	
	System.out.println(linkCount);
	
	int count=0;
	for(WebElement links:link) {
		 String linknames=links.getDomAttribute("href");
		 
	 
		try { 
			URL u1=new URL(linknames);
		 HttpsURLConnection  https=(HttpsURLConnection)((Object) u1).openConnection();
		https.connect(); 
		int code=https.getResponseCode();
		
		if (code==400 || code==500) {
			count++;
			System.out.println(count+ " "+linknames+" ==> "+ code);
		
		}}catch(Exception e) {
			System.out.println(e +"   "+"exception handled");
			
		}
		
	}
	}

	

}
