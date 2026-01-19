package testCases;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
//import utilities.DataProviders;

public class TC_003LoginDDT  extends BaseClass{
	@Test(dataProvider="LoginData",groups="DataDriven")//dataProviderClass=DataProviders.class
	public void TC_003LoginDDT(String email,String pwd,String exp)
	{
		logger.info("** starting TC_003LoginDDT **");
		try {
		//home page
		HomePage hp=new HomePage(driver);
		hp.clickmyaccount();
		hp.clicklogin();
				
	     //login page
		LoginPage lp=new LoginPage(driver);
		lp.setemail(email);
		lp.setpassword(pwd);
		lp.clicklogin();
				
		//my account page
		MyAccountPage macc=new MyAccountPage(driver);
	    boolean targetpage=macc.isMyAccountPageExists();
	    
	    if(exp.equalsIgnoreCase("Valid"))
	    {
	    	if(targetpage==true)
	    	{
	    		macc.clicklogout();
	    		Assert.assertTrue(true);
	   
	    	}
	    	else
		    {
		    	Assert.assertTrue(false);
		    }
	    }
	    if(exp.equalsIgnoreCase("invalid"))
	    {
	    	if(targetpage==true)
	    	{
	    		macc.clicklogout();
	    		Assert.assertTrue(false);
	   
	    	}
	    	else
	    	{
	    		Assert.assertTrue(true);
	    	}
	    }
		}
		catch(Exception e)
		{
			Assert.fail();
		}
	    logger.info("** finished TC_003LoginDDT **");
	    
	}

}
