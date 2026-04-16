package Pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Medicaltourism {
	WebDriver driver;
	
	
		public Medicaltourism (WebDriver driver) 
		{
			this.driver=driver;
			PageFactory.initElements( driver,this);
		}
		public String medicalurl()
		{
			return driver.getCurrentUrl();
		}
		public String medicaltitleverification() {
			return driver.getTitle();
			
		}

}
