package Utility;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import org.testng.annotations.Parameters;

public class BaseClass

{
	public WebDriver driver;
	
	@BeforeMethod
	@Parameters("Browser")
	
	public void LaunchBrowser(String Browsername) throws InterruptedException
	{
		if(Browsername.equals("Chrome"))
		{
		
		driver =new ChromeDriver();
		}
		if(Browsername.equals("Edge"))
		{
		
		driver =new EdgeDriver();
		}
		
		driver.get("https://www.myntra.com/");
		
		Thread.sleep(3000);
		
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		Assert.assertEquals(driver.getTitle(), "Online Shopping for Women, Men, Kids Fashion & Lifestyle - Myntra");
		
		 Thread.sleep(3000);
		 
	}
	
	@AfterMethod
	
	public void LaunchQuit()
	{
		driver.quit();
	}

}
