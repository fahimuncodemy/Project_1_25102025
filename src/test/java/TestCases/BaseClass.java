package TestCases;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {

	WebDriver driver;
	Properties prop;
	
	@BeforeClass(groups= {"sanity","regression"})
//	@Parameters({"browser"})
	public void setUp() throws IOException
	{
		ChromeOptions option= new ChromeOptions();
		
		File file= new File(System.getProperty("user.dir")+"\\TestData\\AdBlock-—-block-ads-across-the-web-Chrome-Web-Store.crx");
		option.addExtensions(file);
		
		FileReader propfile= new FileReader("./src/test/resources/config.properties");
		prop= new Properties();
		prop.load(propfile);
		
//		switch(bro)
//		{
		driver= new ChromeDriver(option);
//		case "firefox": driver= new FirefoxDriver();break;
//		default: System.out.println("Invalid browser name...");return;
//		}
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(8));
		driver.get(prop.getProperty("appURL"));
		driver.manage().window().maximize();
	}
	@AfterClass
	public void tearDown()
	{
		driver.quit();
	}
	
	public String randString()
	{
		String generateString= RandomStringUtils.randomAlphabetic(6);
		return generateString;
	}
	
	public String randNumber()
	{
		String generateNumber= RandomStringUtils.randomNumeric(5);
		return generateNumber;
	}
}
