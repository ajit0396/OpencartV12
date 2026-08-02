package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass{
	
	@Test(groups= {"Sanity", "Master"})
	public void verify_Login()
	{
		logger.info("*** Starting TC002_LoginTest...***");
		
		//HomePage
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		logger.info("Clicked on MyAccount Link...");
		
		hp.clickLogin();
		logger.info("Clicked on Login Link...");
		
		//Login
		LoginPage lpage = new LoginPage(driver);
		lpage.setusername(p.getProperty("username"));
		logger.info("set username...");
		

		lpage.setpassword(p.getProperty("password"));
		logger.info("set password...");
		
		lpage.clicklogin();
		logger.info("click on Login...");
		
		//MyAccount
		MyAccountPage macc = new MyAccountPage(driver);
		boolean targetPage = macc.isMyAccountPageExists();
		
		Assert.assertTrue(targetPage);
		
		logger.info("***Finished TC002_LoginPage***");
		
	}
	
	
	
	

}
