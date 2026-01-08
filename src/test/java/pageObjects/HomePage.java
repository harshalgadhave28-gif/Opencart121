 package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{
	
	//constuctor 
	public HomePage(WebDriver driver) {
		super(driver);
	}
	
	// locator 
	@FindBy(xpath="//p[@class='oxd-text oxd-text--p orangehrm-login-forgot-header']")
	WebElement lnkRegister;
	
	@FindBy(xpath="//i[@class='oxd-icon bi-caret-down-fill oxd-userdropdown-icon']")
	WebElement lnkMenu;
	
	@FindBy(xpath = "//a[normalize-space()='Logout']")
	WebElement lnkLogout;
	
	// method 
	public void clickRegister() {
		lnkRegister.click();
	}
	
	public void clickmenu() {
	lnkMenu.click();	
	}
	
	public void clicklogout() {
		lnkLogout.click();
	}
	
}
