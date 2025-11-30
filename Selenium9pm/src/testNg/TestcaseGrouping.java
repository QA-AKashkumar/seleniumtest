package testNg;

import org.testng.annotations.Test;

public class TestcaseGrouping {
	
	@Test(groups={"smoke","regression"})
	
	public void TC1() throws Exception{
		System.out.println("smoke reg");
		
	}
	@Test(groups={"smoke"})

	public void TC2() throws Exception{
		System.out.println("smoke ");

		
}
	
	@Test(groups={"regression"})
	public void TC3() throws Exception{
		System.out.println("reg");
}
	@Test(groups={"regression","regression"})
	
	public void TC4() throws Exception{
		System.out.println("reg reg");
		
	}
	@Test(groups={"smoke","regression","system testing"})
	
	public void TC5() throws Exception{
		System.out.println("smoke reg sys");

		
	}
	
}