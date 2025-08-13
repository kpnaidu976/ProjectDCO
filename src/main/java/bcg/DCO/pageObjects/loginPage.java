package bcg.DCO.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class loginPage {
	
	WebDriver driver;
	
	public loginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "Username")
	WebElement userInput;
	
	@FindBy(id = "password")
	WebElement passwordInput;
	
	@FindBy(xpath = "//[@type='submit']")
	WebElement loginButton;
	
	public void enterUsername(String username) {
		userInput.sendKeys(username);	
	}
	
	public void enterPassword(String password) {
		passwordInput.sendKeys(password);
	}
	
	public void clickLogin() {
		loginButton.click();
	}
	
	public void loginToApp(String username, String password) {
		enterUsername(username);
		enterPassword(password);
		clickLogin();
	}
	
	
	
	

}
