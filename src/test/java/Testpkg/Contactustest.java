package Testpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;

import Basepkg.Baseclass;
import Pagepkg.Contactuspage;


public class Contactustest extends Baseclass{
		@Test(priority=1)
		public void titletest() throws Exception
		{
			test=extent.createTest("contact");
		Thread.sleep(2000);
		Contactuspage ob=new Contactuspage(driver);
		String title=ob.title();
		AssertJUnit.assertEquals(title,"Contact us – Just Dental | find more reasons to smile");
		}
		@Test(priority=2)
		public void Contacttext() throws Exception
		{
			Thread.sleep(2000);
		Contactuspage ob=new Contactuspage(driver);
		ob.text();
			
		}
		@Test(priority=2)
		public void Contactaddress() throws Exception
		{
			Thread.sleep(2000);
		Contactuspage ob=new Contactuspage(driver);
		ob.Address();
			
		}
		@Test(priority=3)
		public void contactphone() throws Exception
		{
			Thread.sleep(2000);
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollBy(0, 250);");
			String actualno=driver.findElement(By.xpath("/html/body/div[1]/div/div[3]/div/div/div/div[1]/div[3]/div/div/div/div/p[1]")).getText();
			String expno="0479-2334114";
			if(actualno.equals(expno))
			{
				System.out.println("contact number is"+actualno);
			}
			else
			{
				System.out.println("fail");
			}
			 
		}
		

}
