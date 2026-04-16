package Testpkg;

import org.testng.AssertJUnit;
import org.testng.annotations.Test;

import Basepkg.Baseclass;

import Pagepkg.Medicaltourism;

public class Medicaltourismtest extends Baseclass{
	@Test(priority=1)
	public void Medicalurrlverification() throws Exception
	{
		test=extent.createTest("medical");
	Thread.sleep(2000);
	Medicaltourism ob=new Medicaltourism(driver);
	String actualurl=driver.getCurrentUrl();
	String expurl="https://justdentalclinic.com/medical-tourism/";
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
	public void Medicaltitletest() throws Exception
	{
		//test=extent.createTest("home");
	Thread.sleep(2000);
	Medicaltourism ob=new Medicaltourism(driver);
	String title=ob.medicaltitleverification();
	AssertJUnit.assertEquals(title,"MedicalTourism | find more reasons to smile – multispeciality dental clinic and orthodontic centre");
	
	} 

}
