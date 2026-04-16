package Testpkg;
import org.testng.annotations.Test;
import Basepkg.Baseclass;
import Pagepkg.Servicepage;

public class Servicetest extends Baseclass{
	
	@Test(priority=1)
	public void servicemenu() throws Exception
	{
		test=extent.createTest("Service");
	Thread.sleep(2000);
		Servicepage ob=new Servicepage(driver);
		ob.selectser();
		
	}
	@Test(priority=2)
	public void RootcanalTitiletext() throws Exception
	{
		//test=extent.createTest("home");
	Thread.sleep(2000);
		Servicepage ob=new Servicepage(driver);
		ob.roottext();
		
	}
	@Test(priority=3)
	public void contacttreatment() throws Exception
	{
		Thread.sleep(2000);
		Servicepage ob=new Servicepage(driver);
		ob.contact();
	}
	@Test(priority=4)
	public void Emailcontact () throws Exception
	{
		Thread.sleep(2000);
		Servicepage ob=new Servicepage(driver);
		ob.contactdetail();
	}
	@Test(priority=5)
	public void medicalclick () throws Exception
	{
		Thread.sleep(2000);
		Servicepage ob=new Servicepage(driver);
		ob.medicalclick();
	}
	@Test(priority=6)
	public void blogpageclick () throws Exception
	{
		Thread.sleep(2000);
		Servicepage ob=new Servicepage(driver);
		ob.blogclick();
	}

}
