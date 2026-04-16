package Pagepkg;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {
WebDriver driver;
	
@FindBy(xpath="//*[@id=\"menu-item-2294\"]/a")
WebElement about;
@FindBy(xpath="/html/body/div[3]/a[2]/i")
WebElement whatsbtn;
	public Homepage (WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements( driver,this);
	}
	public String titleverification() {
		return driver.getTitle();
		
	}
	public void linkcount()
	{
		
		List<WebElement> linklist=driver.findElements(By.tagName("a"));
		int nooflinks=linklist.size();
		System.out.println("total no of links"+nooflinks);
	}
	public void logo()
	{
		boolean logo = driver.findElement(By.xpath("//*[@id=\"rs-header\"]/div/div/div[1]/a/img")).isDisplayed();
		if(logo)
		{
			System.out.println("logo is present");
		}
		else
		{
			System.out.println("logo is not present");
		}
		
	}
	public void whats()
	{
		boolean btn = driver.findElement(By.xpath("/html/body/div[3]/a[2]/i")).isEnabled();
		if(btn)
		{
			System.out.println("Whatsapp button is enabled");
		}
		else
		{
			System.out.println("Whatsapp button is not enabled");
		}

	}

	public void abt()
	{
		about.click();
	}

}
