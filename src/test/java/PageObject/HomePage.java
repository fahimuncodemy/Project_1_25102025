package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{

	WebDriver driver;
	
	public HomePage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//a[text()='Join Us']")
	@CacheLookup
	public WebElement regBtn;
	
	@FindBy(xpath="//a[text()='Login']")
	@CacheLookup
	WebElement logBtn;
	
	@FindBy(xpath="//div[@class='navbar-header pull-left']/a")
	@CacheLookup
	WebElement homeHead;
	
	public void clickReg()
	{
		regBtn.click();
	}
	
	public void clickLog()
	{
		logBtn.click();
	}
	
	public void clickHead()
	{
		homeHead.click();
	}
}
