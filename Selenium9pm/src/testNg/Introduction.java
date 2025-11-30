package testNg;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Introduction {

	@Test
	public void m1() {
		
	System.out.println("test ng installed");
		

	}
	
	
	@BeforeTest
	public void m2() {
		
		System.out.println("before test");
		
	}
	
	@BeforeSuite
	public void m3() {
	
	System.out.println("before suite");
	
	}
	
	@BeforeMethod
	public void m4() {
		
		System.out.println("before method");
		
	}
	
	@BeforeClass
	public void m5() {
		
		System.out.println("before class");
		
	}
	
			
	
	@AfterTest
	public void m6() {
		
		System.out.println("after test");
		
	}
	
	@AfterSuite
	public void m7() {
	
	System.out.println("after suite");
	
	}
	
	@AfterMethod
	public void m8() {
		
		System.out.println("after method");
		
	}
	
	@AfterClass
	public void m9() {
		
		System.out.println("after class");
		
	}
	
	
}