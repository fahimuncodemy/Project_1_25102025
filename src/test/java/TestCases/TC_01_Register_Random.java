package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import PageObject.AccountPage;
import PageObject.ActionsMetClass;
import PageObject.EntryPage;
import PageObject.HomePage;
import PageObject.RegistrationPage;

public class TC_01_Register_Random extends BaseClass{

	@Test(groups="regression")
	public void acc_Register()
	{
		EntryPage ep=new EntryPage(driver);
		HomePage hp=new HomePage(driver);
		RegistrationPage rp=new RegistrationPage(driver);
		AccountPage ap=new AccountPage(driver);
		Faker fake= new Faker();
		ActionsMetClass amc= new ActionsMetClass();
		
		String username=fake.name().firstName();
		String password= fake.internet().password();
		String name= fake.name().firstName();
		
//		ep.clickHome();
//		hp.clickReg();
//		rp.clickDrop();
//		rp.clickOpt();
//		rp.enterBname(name);
//		rp.enterUname(username);
//		rp.enterEmail(fake.internet().emailAddress());
//		rp.enterPass(password);
//		rp.enterCPass(password);
//		rp.clickAgree();
//		rp.clickRegister(driver);
		
		amc.clickBtn(driver, ep.homebtn);
		amc.clickBtn(driver, hp.regBtn);
		amc.clickBtn(driver, rp.drpBtn);
		amc.clickBtn(driver, rp.menuList.get(1));
		amc.enterText(driver, rp.Bname, name);
		amc.enterText(driver, rp.Uname, username);
		amc.enterText(driver, rp.Uemail, fake.internet().emailAddress());
		amc.enterText(driver, rp.Upass, password);
		amc.enterText(driver, rp.conf_pass, password);
		amc.clickBtn(driver, rp.agreement);
		amc.clickBtn(driver, rp.regBtn);
		
		System.out.println(username+"\t"+password+"\t"+name);
		System.out.println(amc.getText(ap.accHead));
		Assert.assertTrue(amc.getText(ap.accHead).contains(name));
	}
}
