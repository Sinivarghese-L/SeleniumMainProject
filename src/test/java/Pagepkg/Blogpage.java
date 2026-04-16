package Pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Blogpage {
WebDriver driver;
@FindBy(xpath="/html/body/div[1]/header/div/div/nav[1]/div[1]/div/ul/li[6]/a")
WebElement con;
	
	
		public Blogpage (WebDriver driver) 
		{
			this.driver=driver;
			PageFactory.initElements( driver,this);
		}
		public String bloglurl()
		{
			return driver.getCurrentUrl();
		}
		public String blogtitleverification() {
			return driver.getTitle();
			
		}
		public void contact()
		{
			con.click();
		}

}
