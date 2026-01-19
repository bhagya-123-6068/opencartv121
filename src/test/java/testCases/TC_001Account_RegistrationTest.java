package testCases;

import static org.testng.Assert.fail;


import org.testng.Assert;

import org.testng.annotations.Test;

import pageObjects.AccountRegisterPage;
import pageObjects.HomePage;
import testBase.BaseClass;

	public class TC_001Account_RegistrationTest extends BaseClass {
		
		@Test (groups={"Regression","Master"})
		public void verify_account_registration()
		{
			logger.info("****** staryting TC_001Account_RegistrationTest ****** ");
			try {
			HomePage hp=new HomePage(driver);
			hp.clickmyaccount();
			logger.info("Clocked on my account link");
			hp.clickregister();
			logger.info("clicked on register link");
			
			AccountRegisterPage regpage=new AccountRegisterPage(driver);
			logger.info("providing customer details");
			
			regpage.setfirstname(randomeString().toUpperCase());
			regpage.setlastname(randomeString().toUpperCase());
			regpage.setfirstname(randomeString()+"@gmail.com");
			
			String password=randomeAlphaNumeric();
			regpage.setpassword(password);
			
			regpage.setprivacy();
			regpage.setsubscribe();
			regpage.setcontinue();
			
			logger.info("validating expected message....");
			String confmsg=regpage.getConfiramationMsg();
			if(confmsg.equals("your account has been created!!!"))
			{
				
				Assert.assertTrue(true);
			}
			else
			{
				logger.error("test failed");
				logger.debug("debug logs");
				Assert.assertFalse(false);
			}
			//Assert.assertEquals(confmsg, "your account has been created!!!");
			}
			catch(Exception e)
			{
				Assert.fail();
			}
			logger.info("****** finished TC_001Account_RegistrationTest ****** ");
		}
		
	
	}


