package PageObject;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ActionsMetClass {

	JavascriptExecutor js;
	
	public void enterText(WebDriver driver, WebElement element, String text) {
		
		js= (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView();", element);
		element.sendKeys(text);
	}
	
	public void clickBtn(WebDriver driver, WebElement element) {
		js= (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView();", element);
		element.click();
	}
	
	public String getText(WebElement element) {
		return element.getText();
	}
}
