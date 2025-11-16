package PageObject;

import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

public class RegistrationPage extends BasePage{

	WebDriver driver;
	JavascriptExecutor js;
	
	public RegistrationPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//button[@data-id='UserRole']")
	@CacheLookup
	public WebElement drpBtn;
	
	@FindBy(xpath="//ul[@role='menu']/li")
	@CacheLookup
	public List<WebElement> menuList;
	
	@FindBy(id="DetailName")
	@CacheLookup
	public WebElement Bname;
	
	@FindBy(id="UserUsername")
	@CacheLookup
	public WebElement Uname;
	
	@FindBy(id="UserEmail")
	@CacheLookup
	public WebElement Uemail;
	
	@FindBy(id="UserPassword")
	@CacheLookup
	public WebElement Upass;
	
	@FindBy(id="UserPassword1")
	@CacheLookup
	public WebElement conf_pass;
	
	@FindBy(xpath="//input[@name='terms']")
	@CacheLookup
	public WebElement agreement;
	
	@FindBy(xpath="//button[@type='submit']")
	@CacheLookup
	public WebElement regBtn;
	
	public void clickDrop()
	{
		drpBtn.click();
	}
	
	public void clickOpt()
	{
		menuList.get(1).click();
	}
	
	public void enterBname(String name)
	{
		Bname.sendKeys(name);
	}
	
	public void enterUname(String username)
	{
		Uname.sendKeys(username);
	}
	
	public void enterEmail(String email)
	{
		Uemail.sendKeys(email);
	}
	
	public void enterPass(String pass)
	{
		Upass.sendKeys(pass);
	}
	
	public void enterCPass(String pass)
	{
		conf_pass.sendKeys(pass);
	}
	
	public void clickAgree()
	{
		agreement.click();
	}
	
	public void clickRegister(WebDriver driver)
	{
		js= (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView();", regBtn);
		regBtn.click();
	}
}
