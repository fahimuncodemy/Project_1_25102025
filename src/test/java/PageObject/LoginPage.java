package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{

	WebDriver driver;
	
	public LoginPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(id="UserUsername")
	@CacheLookup
	WebElement username;
	
	@FindBy(id="UserPassword")
	@CacheLookup
	WebElement password;
	
	@FindBy(xpath="//button[@type='submit']")
	@CacheLookup
	WebElement logbtn;
	
	public void setUser(String user)
	{
		username.sendKeys(user);
	}
	
	public void setPass(String pass)
	{
		password.sendKeys(pass);
	}
	
	public void loginBtn()
	{
		logbtn.click();
	}
}
