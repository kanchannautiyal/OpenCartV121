package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC_001_AccountRegistrationTest extends BaseClass {
	
	@Test(groups= {"regression","master"})
	public void verify_account_registration()
	{
		logger.info("********* Starting AccountRegistartion Test ************");
		
		try {
		HomePage hp = new HomePage(driver);
		logger.info("Logged into My account ");
		hp.ClickMyAccount();
		logger.info("Clicked into Register button ");
		hp.ClickRegister();
	
		
		AccountRegistrationPage regpage = new AccountRegistrationPage(driver);
		logger.info(" Customer Details ");
		regpage.setFirstname(randomString().toUpperCase());
		regpage.setLastname(randomString().toUpperCase());
		regpage.setEmail(randomString()+"@gmail.com");
		
		regpage.setTelephone(randomNumber());
		String password = randomAlphaNumeric();
		regpage.setPassword(password);
		regpage.setConfirmPassword(password);
		regpage.setPrivacyPolicy();
		regpage.clickContinue();
		logger.info("Validating expected msg");
		String confmsg=regpage.getConfirmationMsg();
		Assert.assertEquals(confmsg, "Your Account Has Been Created!");
		
		
		
	}catch(Exception e) {
		logger.error("error occured");
		logger.debug("debug fail");
		Assert.fail();
	}
		logger.info("******** Finished TC001 AccountRegistartion Test*************");
	}
	
	

}
