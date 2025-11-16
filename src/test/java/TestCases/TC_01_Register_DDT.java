package TestCases;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.github.javafaker.Faker;

import PageObject.AccountPage;
import PageObject.EntryPage;
import PageObject.HomePage;
import PageObject.RegistrationPage;
import Utilities.DataProviders;

public class TC_01_Register_DDT extends BaseClass{

	@Test(dataProvider="RegisterData", dataProviderClass= DataProviders.class)
	public void account_Register(String B_name, String email, String Username, String password, String confPass) throws InterruptedException
	{
		EntryPage ep=new EntryPage(driver);
		HomePage hp=new HomePage(driver);
		RegistrationPage rp=new RegistrationPage(driver);
		AccountPage ap=new AccountPage(driver);
		Faker fake= new Faker();
		
//		String username=fake.name().firstName();
//		String password= fake.internet().password();
//		String name= fake.name().firstName();
		Thread.sleep(5000);
		ep.clickHome();
		hp.clickReg();
		rp.clickDrop();
		rp.clickOpt();
		rp.enterBname(B_name);
		rp.enterUname(Username);
		rp.enterEmail(email);
		rp.enterPass(password);
		rp.enterCPass(confPass);
		rp.clickAgree();
		rp.clickRegister(driver);
		Thread.sleep(2000);
//		System.out.println(Username+"\t"+password+"\t"+name);
		System.out.println(ap.getAccHead());
		SoftAssert sa= new SoftAssert();
	
		sa.assertTrue(ap.getAccHead().contains(B_name));
		
		ap.profileBtn();
		ap.clickLogout();
		hp.clickHead();
		
		sa.assertAll();
	}
}
