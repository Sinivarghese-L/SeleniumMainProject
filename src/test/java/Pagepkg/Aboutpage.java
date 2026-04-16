package Pagepkg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Aboutpage {
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"page\"]/div[1]/div[1]/div/div/div/div/div/h1")
	WebElement abttxt;
	@FindBy(xpath="/html/body/div[3]/a[2]/i")
	WebElement whatsbtn;
	@FindBy(xpath="//*[@id=\"search-2\"]/form/div/input")
	WebElement sear;
	@FindBy(xpath="//*[@id=\"recent-posts-2\"]/ul/li[1]/a")
	WebElement laser;
	@FindBy(xpath="//*[@id=\"post-1397\"]/div[2]/div[2]/p[3]/text()")
	WebElement laserdet;
	@FindBy(xpath="//*[@id=\"menu-item-2289\"]/a")
	WebElement service;
	
	
	
		public Aboutpage (WebDriver driver) 
		{
			this.driver=driver;
			PageFactory.initElements( driver,this);
		}
		public void abouttext() {
		String exptext=	abttxt.getText();
		String acttext="About Us";
		Assert.assertEquals(exptext, acttext);
		
		}
		public void sear()
		{
			sear.sendKeys("Aligners",Keys.ENTER);
			 driver.navigate().back();
		}
		public void laserclick()
		{
			laser.click();
		}
		public void laserpara() {
			 WebElement paragraph = driver.findElement(By.cssSelector("p"));

			 String paragraphText = paragraph.getText();
			System.out.println("Laser Treatment details are:-"+paragraphText );
		}
		public void serviceclick()
		{
			service.click();
		}

}
