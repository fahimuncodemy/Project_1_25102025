package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObject.AccountPage;
import PageObject.EntryPage;
import PageObject.HomePage;
import PageObject.LoginPage;

public class TC_01_LoginTest extends BaseClass{

	@Test(groups="sanity")
	public void verify_login()
	{
		EntryPage ep=new EntryPage(driver);
		HomePage hp=new HomePage(driver);
		LoginPage rp=new LoginPage(driver);
		AccountPage ap=new AccountPage(driver);
		
		ep.clickHome();
		hp.clickLog();
		rp.setUser("Gusikowski");
		rp.setPass("2qlfgwk7zv");
		rp.loginBtn();
		Assert.assertTrue(ap.getHeadText());
	}
}
