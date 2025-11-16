package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

public class AccountPage extends BasePage{

	WebDriver driver;
	
	public AccountPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//a[@class='navbar-brand']/small")
	@CacheLookup
	public WebElement accHead;
	
	@FindBy(xpath="//h1[text()='Slide Show Images']")
	@CacheLookup
	WebElement ssi;
	
	@FindBy(xpath="//i[@class='ace-icon fa fa-caret-down']")
	@CacheLookup
	WebElement profileDrp;
	
	@FindBy(xpath="//ul[@class='dropdown-menu pull-right']/li[5]/a")
	@CacheLookup
	WebElement logBtn;
	
	public String getAccHead()
	{
		return accHead.getText();
	}
	public boolean getHeadText()
	{
		return ssi.isDisplayed();
	}
	
	public void profileBtn()
	{
		profileDrp.click();
	}
	
	public void clickLogout()
	{
		logBtn.click();
	}
}
