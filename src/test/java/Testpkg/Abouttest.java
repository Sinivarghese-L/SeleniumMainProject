package Testpkg;
import org.testng.annotations.Test;
import Basepkg.Baseclass;
import Pagepkg.Aboutpage;


public class Abouttest extends Baseclass{
		@Test(priority=1)
		public void titletest() throws Exception
		{
			test=extent.createTest("about");
		Thread.sleep(2000);
			Aboutpage ob=new Aboutpage(driver);
			ob.abouttext();
		}
		@Test(priority=2)
		public void search() throws Exception
		{
			
		Thread.sleep(2000);
			Aboutpage ob=new Aboutpage(driver);
			ob.sear();
		}
		@Test(priority=3)
		public void Lasertreatment() throws Exception
		{
			
		Thread.sleep(2000);
			Aboutpage ob=new Aboutpage(driver);
			ob.laserclick();
		}
		@Test(priority=4)
		public void Lasertextdetails() throws Exception
		{
			
		Thread.sleep(2000);
			Aboutpage ob=new Aboutpage(driver);
			ob.laserpara();
		}
		@Test(priority=5)
		public void serviceclick() throws Exception
		{
			
		Thread.sleep(2000);
			Aboutpage ob=new Aboutpage(driver);
			ob.serviceclick();
		}
		
		

}
