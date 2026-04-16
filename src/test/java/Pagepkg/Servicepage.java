package Pagepkg;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Servicepage {
WebDriver driver;
	
	@FindBy(xpath="/html/body/div[1]/div/div[1]/div[1]/div/div/h1")
	WebElement rootcanaltext;
	@FindBy(xpath="//*[@id=\"page\"]/div/div[5]/div[1]/div/div/section/div/div/div[2]/div/a")
	WebElement contact;
	@FindBy(xpath="//*[@id=\"contact-address\"]/div[2]/div/div/div/div/p/a[1]")
WebElement email;
	@FindBy(xpath="/html/body/div[1]/header/div/div/nav[1]/div[1]/div/ul/li[4]")
	WebElement medical;
	@FindBy(xpath="//*[@id=\"menu-item-2290\"]/a")
			WebElement blog;
	
	
	public Servicepage (WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements( driver,this);
	}
	public void roottext() {
		boolean text = driver.findElement(By.xpath("/html/body/div[1]/div/div[1]/div[1]/div/div/h1")).isDisplayed();
		if(text)
		{
			System.out.println("Rootcanal page text is diplayed");
		}
		else
		{
			System.out.println("Whatsapp button is not enabled");
		}

	}
	public void selectser() throws Exception
	{
		
		WebElement menuelement=driver.findElement(By.xpath("/html/body/div[1]/header/div/div/nav[1]/div[1]/div/ul/li[3]/ul/li[4]/a"));
		Thread.sleep(2000);
		menuelement.click();
	}
	public void contact()
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 250);");
		contact.click();
	}
	public void contactdetail()
	{
		String emailid=email.getText();
		System.out.println("Email contact is:"+emailid);
	}
	public void medicalclick()
	{
		medical.click();
	}
	public void blogclick()
	{
		blog.click();
	}
	
}
