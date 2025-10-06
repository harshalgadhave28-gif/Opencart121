 package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage {
	
	
	public AccountRegistrationPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath = "//input[@placeholder='Username']")
	WebElement textUsername;
	
	@FindBy(xpath="//input[@placeholder='Password']")
	WebElement txtPassword;
	
	@FindBy(xpath = "//button[normalize-space()='Login']")
	WebElement btnClick;
	
	@FindBy(xpath = "//h6[normalize-space()='Dashboard']")
	WebElement msgConformation;
	
	
	public void setUserName(String uname) {
		textUsername.sendKeys(uname);
	}
	
	public void setPassword(String fname) {
		txtPassword.sendKeys(fname);
	}
	
	public void ClickContinue() {
		btnClick.click();
	}
	
	
	public String getConformationMsg() {
		
		try {
			return (msgConformation.getText());
			
		} catch (Exception e) {
			return (e.getMessage());
		}
	}
}

