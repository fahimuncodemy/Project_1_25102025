package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

public class EntryPage extends BasePage{

	WebDriver driver;
	
	public EntryPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//a[text()='Home']")
	@CacheLookup
	public WebElement homebtn;
	
	@FindBy(id="banner-name")
	@CacheLookup
	WebElement userName;
	
	@FindBy(id="banner-email")
	@CacheLookup
	WebElement userEmail;
	
	@FindBy(id="banner-phone")
	@CacheLookup
	WebElement userPhone;
	
	public void clickHome()
	{
		homebtn.click();
	}
	
	public void enterName(String name)
	{
		userName.sendKeys(name);
	}
	
	public void enterEmail(String email)
	{
		userEmail.sendKeys(email);
	}
	
	public void enterPhone(String phone)
	{
		userPhone.sendKeys(phone);
	}
}
