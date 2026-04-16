package Testpkg;

import org.testng.AssertJUnit;
import org.testng.annotations.Test;

import Basepkg.Baseclass;
import Pagepkg.Blogpage;
import Pagepkg.Medicaltourism;

public class Blogtest extends Baseclass{
	@Test(priority=1)
	public void Blogurrlverification() throws Exception
	{
		test=extent.createTest("Blog");
	Thread.sleep(2000);
	Blogpage ob=new Blogpage(driver);
	String actualurl=driver.getCurrentUrl();
	String expurl="https://justdentalclinic.com/blog/";
	if(actualurl.equals(expurl))
	{
		System.out.println("pass");
	}
	else
	{
		System.out.println("fail");
	}
	
	} 
	@Test(priority=2)
	public void Blogtitletest() throws Exception
	{
		//test=extent.createTest("home");
	Thread.sleep(2000);
	Blogpage ob=new Blogpage(driver);
	String title=ob.blogtitleverification();
	AssertJUnit.assertEquals(title,"Blog | find more reasons to smile – multispeciality dental clinic and orthodontic centre");
	
	}  
	@Test(priority=2)
	public void contactclick() throws Exception
	{
		Thread.sleep(2000);
		Blogpage ob=new Blogpage(driver);
		ob.contact();
	}

}
