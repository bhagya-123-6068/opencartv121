package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegisterPage  extends BasePage{
	WebDriver driver;
	
	public AccountRegisterPage(WebDriver driver)
	{
		super(driver);
		
	}
	
	@FindBy(xpath="//input[@id='input-firstname']")
	WebElement txtfirstname;
	
	@FindBy(xpath="//input[@id='input-lastname']")
	WebElement txtlastname;
	
	@FindBy(xpath="//input[@id='input-email']")
	WebElement txtemail;
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement txtpassword;
	
	@FindBy(xpath="//input[@id='input-confirm-password']")
	WebElement txtconfimpassword;
	
	@FindBy(xpath="//input[@id='input-newsletter']")
	WebElement chsubscribe;
	
	@FindBy(xpath="//input[@name='agree']")
	WebElement chprivacy;
	
	@FindBy(xpath="//button[normalize-space()='Continue']")
	WebElement btncontinue;
	
	@FindBy(xpath="//h1[normalize-space()='your account has been created!']")
	WebElement msgconfirmation;
	
	public void setfirstname(String fname)
	{
		txtfirstname.sendKeys(fname);
	}
	
	public void setlastname(String lname)
	{
		txtlastname.sendKeys(lname);
	}
	
	public void setemail(String email)
	{
		txtemail.sendKeys(email);
	}
	
	public void setpassword(String pwd)
	{
		txtpassword.sendKeys(pwd);
	}
	
	public void setconpassword(String conpwd)
	{
		txtconfimpassword.sendKeys(conpwd);
	}
	
	public void setprivacy()
	{
		chprivacy.click();
	}
	
	public void setsubscribe()
	{
		chprivacy.click();
	}
	
	public void setcontinue()
	{
		btncontinue.click();
	}
	
	public String getConfiramationMsg()
	{
		try
		{
			return(msgconfirmation.getText());
		}
		catch(Exception e)
		{
			return(e.getMessage());
		}
	}

}
