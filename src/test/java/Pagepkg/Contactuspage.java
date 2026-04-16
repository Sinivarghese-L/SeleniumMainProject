package Pagepkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Contactuspage {
WebDriver driver;
	
	@FindBy(xpath="/html/body/div[1]/div/div[1]/div/div/div/h1")
	WebElement text;
	@FindBy(xpath="/html/body/div[1]/div/div[3]/div/div/div/div[1]/div[3]/div/div/div/div/p[1]")
	WebElement ph;
	
	
	public Contactuspage (WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements( driver,this);
	}
	public String title()
	{
		return driver.getTitle();
		
	}
	public void text()
	{
		
		String acttext=text.getText();
		System.out.println("Text of contact us page is:"+acttext);
	}
	public void Address() {
		 WebElement paragraph = driver.findElement(By.xpath("/html/body/div[1]/div/div[3]/div/div/div/div[1]/div[1]/div/div/div/div/p[2]"));

		 String paragraphText = paragraph.getText();
		System.out.println("Address of clinic is:-"+paragraphText );
	}
	public String phone()
	{
		return ph.getText();
	}

}
