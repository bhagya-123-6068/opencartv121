package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC_002LoginTest extends BaseClass {
	
	@Test(groups={"Sanity","Master"})
	public void verify_login()
	{
		logger.info("***starting TC_002LoginTest ***");
		
		try {
		//home page
		HomePage hp=new HomePage(driver);
		hp.clickmyaccount();
		hp.clicklogin();
		
		//login page
		LoginPage lp=new LoginPage(driver);
		lp.setemail(p.getProperty("email"));
		lp.setpassword(p.getProperty("password"));
		lp.clicklogin();
		
		//my account page
		MyAccountPage macc=new MyAccountPage(driver);
	    boolean targetpage=macc.isMyAccountPageExists();
	    
	    //Assert.assertEquals(targetpage, true,"login failed");
	    Assert.assertTrue(targetpage);
		}
		catch(Exception e)
		{
			Assert.fail();
		}
	    logger.info("***finished TC_002LoginTest ***");
	}

}
