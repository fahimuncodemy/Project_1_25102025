package PageObjectPack;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WithPageFactory {

	WebDriver driver;
	
	WithPageFactory(WebDriver driver)
	{
		this.driver= driver;
		PageFactory.initElements(driver, this);
	}
	
//	Locators
	@FindBy(name="username")
	WebElement usertxt;
	
	@FindBy(name="password")
	WebElement userpass;
	
	@FindBy(xpath="//button[@type='submit']")
	WebElement loginbtn;
	
//	Action 
	public void setUser(String user)
	{
		usertxt.sendKeys(user);
	}
	
	public void setPass(String pass)
	{
		userpass.sendKeys(pass);
	}
	
	public void clicklog()
	{
		loginbtn.click();
	}
}
