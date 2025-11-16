package PageObjectPack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WithoutPageFactory {

	WebDriver driver;
	
	WithoutPageFactory(WebDriver driver)
	{
		this.driver= driver;
	}
	
//	Locators
	By usertxt= By.name("username");
	By passtxt= By.name("password");
	By login_btn= By.xpath("//button[@type='submit']");
	
//	Actions
	public void setUser(String user)
	{
		driver.findElement(usertxt).sendKeys(user);
	}
	
	public void setPass(String pass)
	{
		driver.findElement(passtxt).sendKeys(pass);
	}
	
	public void clicklog()
	{
		driver.findElement(login_btn).click();
	}
}
