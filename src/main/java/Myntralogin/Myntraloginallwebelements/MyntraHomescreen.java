package Myntralogin.Myntraloginallwebelements;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class MyntraHomescreen {
	
	WebDriver driver;
	
	WebDriverWait a1 =new WebDriverWait(driver, Duration.ofSeconds(10));
	
	@FindBy(xpath="(//a[@class=\"desktop-main\"])[1]")
	WebElement menhoverover;
	
	@FindBy(xpath="//input[@class=\"desktop-searchBar\"]")
	WebElement AossciateDropdown;
	
	@FindBy(xpath="//ul[@class=\"desktop-group\"]/li")
	
	List<WebElement>ListofAssociate;
	
	@FindBy(xpath="//input[@class=\"desktop-searchBar\"]")
	WebElement Doubleclick;
	
	@FindBy(xpath="//input[@class=\"desktop-searchBar\"]")
	WebElement shoesselectclick;
	
	@FindBy(xpath="(//label[@class=\"common-customRadio gender-label\"])[1]")
	WebElement Menradiobutton;
	
	
	public void menhoverover() throws InterruptedException
	{
		Assert.assertEquals(menhoverover.isEnabled()&& menhoverover.isDisplayed(), true);
		
		a1.until(ExpectedConditions.visibilityOf(menhoverover));
		
		Actions A1 =new Actions(driver);
		A1.moveToElement(menhoverover).perform();
		
		Thread.sleep(3000);
	}
	
	public void AossciateDropdown() throws InterruptedException
	{
		Assert.assertEquals(AossciateDropdown.isEnabled()&& AossciateDropdown.isDisplayed(), true);
		a1.until(ExpectedConditions.visibilityOf(AossciateDropdown));
		Thread.sleep(3000);
		AossciateDropdown.sendKeys("Shoes");
		Thread.sleep(3000);
	}
	
	public void ListofAssociate() throws InterruptedException
	{
		int sizecount=ListofAssociate.size();
		Thread.sleep(3000);
		Assert.assertEquals(ListofAssociate.size()>10, true);
		
        
		
		ListofAssociate.get(1).click();
		
	}
	
	public void Doubleclick() throws InterruptedException
	{
		
		Assert.assertEquals(Doubleclick.isDisplayed()&& Doubleclick.isEnabled(), true);
		
		Thread.sleep(3000);
		
		Doubleclick.sendKeys("Shoes");
		
		Thread.sleep(3000);
		
		Assert.assertEquals("Shoes", "Shoes", "Typing Shoes");
		
		Thread.sleep(3000);
		
		Actions A1 =new Actions(driver);
	    A1.doubleClick(Doubleclick).perform();
		Thread.sleep(3000);
	}
	
	public void shoesselectclick() throws InterruptedException
	{
		
		Thread.sleep(3000);
		shoesselectclick.sendKeys("Shoes");
		
		Thread.sleep(5000);
		
		shoesselectclick.sendKeys(Keys.ENTER);
		
		Thread.sleep(5000);
		
	}
	
	public void Menradiobutton() throws InterruptedException
	
	{
		Thread.sleep(3000);
		Assert.assertEquals(Menradiobutton.isDisplayed()&& Menradiobutton.isEnabled(), true);
		
		a1.until(ExpectedConditions.elementToBeClickable(Menradiobutton));
		Menradiobutton.click();
		
		Thread.sleep(6000);
		
	}
	public MyntraHomescreen(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver ,this);
	}

}
