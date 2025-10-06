package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import TestBase.BaseClass;
import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;

public class TC001_AccountRegistrationTest extends BaseClass {
		
	@Test (groups = {"Master","Regression","Sanity"})
	public void verify_account_ragistration() {
		
		logger.info("******** starting tc001_AccountRageistrationtest ********");
		
		try {
		AccountRegistrationPage ar= new AccountRegistrationPage(driver);
		ar.setUserName("Admin");
		ar.setPassword("admin123");
		ar.ClickContinue();
		logger.info("******** clicked on continue button ********");
		logger.info("******** validating expectedmsg ********");

		
		HomePage hm = new HomePage(driver);
		hm.clickmenu();
		hm.clicklogout();
		
		String confmsg=ar.getConformationMsg();
//		Assert.assertEquals(confmsg,"Dashboard");
		if(confmsg.equals("Dashboard!!")) {
			Assert.assertTrue(true);
		}
		else {
			logger.error("Test Failed");
			logger.debug("Debug logs");
			Assert.assertTrue(false);
		}
		}
		catch (Exception e) {
			Assert.fail();
		}
		
		
	}
//	
//	public String randomNumber() {
//		String GeneratedNumbers=RandomStringUtils.randomNumeric(10).randomnumeric;
//		return GeneratedNumbers;
//		
//	}
	
	
}
