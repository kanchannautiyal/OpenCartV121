package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass {
	
	
	@Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class  ,groups = {"datadriven"})
	public void verify_loginDDT(String email,String pwd , String exp) {
		
		logger.info("**************TC003 Started *************");
		
		//Homepage
		try {
				HomePage hp = new HomePage(driver);
				hp.ClickMyAccount();
				hp.ClickLogin();
				
				
				//Login
				LoginPage lp = new LoginPage(driver);
				lp.setEmail(p.getProperty("email"));
				lp.setPassword(p.getProperty("password"));
				lp.ClickLogin();
				
				
				//MyAccount
				MyAccountPage macc = new MyAccountPage(driver);
				boolean targetpage = macc.isMyAccountPageExists();
				/*Data is valid  - login success - test pass  - logout
				Data is valid -- login failed - test fail

				Data is invalid - login success - test fail  - logout
				Data is invalid -- login failed - test pass
				*/
				if(exp.equalsIgnoreCase("Valid")) {
					
					if(targetpage == true) {
						macc.clickLogout();
						Assert.assertTrue(true);
					}
					else {
						Assert.assertTrue(false);
					}
					
				}	
				
				if(exp.equalsIgnoreCase("Invalid")) {
					
					if(targetpage == true) {
						macc.clickLogout();
						Assert.assertTrue(false);
					}
					else {
						Assert.assertTrue(true);
					}
				}
				
		}catch(Exception e) {
			Assert.fail("An exception occured");
		}	
				
				logger.info("**********TC003 finished ***********8");
		
	}

}
















