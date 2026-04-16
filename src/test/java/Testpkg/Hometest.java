package Testpkg;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import Basepkg.Baseclass;
import Pagepkg.Homepage;


public class Hometest extends Baseclass{
	@Test(priority=1)
	public void titletest() throws Exception
	{
	Thread.sleep(2000);
	Homepage ob=new Homepage(driver);
	String title=ob.titleverification();
	AssertJUnit.assertEquals(title,"Just Dental | find more reasons to smile – multispeciality dental clinic and orthodontic centre");
	
	}
	
	
	@Test(priority=2)
	public void logodisplay() throws Exception
	{
	
		Thread.sleep(2000);
		Homepage ob=new Homepage(driver);
		ob.logo();
			
	}
	@Test(priority=3)
	public void link() throws Exception
	{
		Thread.sleep(2000);
		Homepage ob=new Homepage (driver);
		ob.linkcount();
	}
	@Test(priority=4)
	public void whatsappbutton() throws Exception
	{
		Thread.sleep(3000);
		Homepage ob= new Homepage(driver);
		ob.whats();
	}
	@Test(priority=5)
	public void aboutbutton()
	{
		Homepage ob=new Homepage(driver);
		ob.abt();
		
	}
}
