package Basepkg;


import java.lang.reflect.Method;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import Pagepkg.Aboutpage;
import Pagepkg.Blogpage;
import Pagepkg.Contactuspage;
import Pagepkg.Homepage;
import Pagepkg.Medicaltourism;
import Pagepkg.Servicepage;
public class Baseclass {
	public static ExtentSparkReporter reporter;
	public static ExtentTest test;
	public static ExtentReports extent;
	public static WebDriver driver;
	
	public Aboutpage about;
	public Homepage Home;
	public Servicepage Service;
	public Blogpage Blog;
	public Contactuspage contact;
	public Medicaltourism medical;
	@BeforeTest
	public void setUp()
	{
		reporter= new ExtentSparkReporter("C:\\Users\\hp\\eclipse-workspace\\JustDent\\Justdentreport/Dentreport.html");
		reporter.config().setDocumentTitle("Automationreport");
		reporter.config().setReportName("Functional_test");
		reporter.config().setTheme(Theme.DARK);
		extent= new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("Hostname", "localhost");
		extent.setSystemInfo("os", "Windows");
		extent.setSystemInfo("tstname", "abc");
		extent.setSystemInfo("browsername", "chrome");
		
		driver= new ChromeDriver();
		driver.get("https://justdentalclinic.com/");
	}
	@BeforeMethod
	public void mthd(Method method)
	{
		Home=new Homepage(driver);
		about=new Aboutpage(driver);
		Service=new Servicepage(driver);
		Blog= new Blogpage(driver);
		medical=new Medicaltourism(driver);
		contact=new Contactuspage(driver);
		
		test=extent.createTest(method.getName());
	}
	@AfterMethod
	public void aftmethod(ITestResult result) throws Exception
	{
		if(result.getStatus()==ITestResult.FAILURE)
		{
			test.log(Status.FAIL, "tests are failed"+result.getName());
			test.log(Status.FAIL, "tests are failed"+result.getThrowable());
			
		}
		else if(result.getStatus()==ITestResult.SKIP)
		{
			test.log(Status.SKIP, "tests are skipped"+result.getName());
		}
		else if(result.getStatus()==ITestResult.SUCCESS)
		{
			test.log(Status.PASS, "tests are Passed"+result.getName());
		}
		
	}
	@AfterTest
	public void teardown() {
		extent.flush();
		driver.quit();
	}


}
