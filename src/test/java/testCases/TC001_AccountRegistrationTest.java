package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass{
	
	
	@Test(groups= {"Regression", "Master"})
	public void verify_account_registration()
	{	
		logger.info("*** Starting TC001_AccountRegistrationTest***");
		
		try
		{
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		logger.info("Clicked on MyAccount Link...");
		
		hp.clickRegister();
		logger.info("Clicked on Register Link...");
		
		AccountRegistrationPage regpage = new AccountRegistrationPage(driver);
		
		logger.info("Providing customer details...");
		
		String firstname = randomString().toUpperCase();
		logger.info("Entering First Name: {}", firstname);
		regpage.setFirstName(firstname);
		
		String lastname = randomString().toUpperCase();
		logger.info("Entering First Name: {}", lastname);
		regpage.setLastName(lastname);
		
		String email= randomString()+"@gmail.com";
		logger.info("Generated Email: {}", email);
		regpage.setEmail(email);
		
		String telno=randomNumber();
		logger.info("Phone Number : {}", telno);
		regpage.setTelephone(telno);
		
		String password = randomAlphaNumeric();
		
		logger.info("Password: {}", password);
		regpage.setPassword(password);
		
		regpage.setconfirmPassword(password);
		
		regpage.setPrivacyPolicy();
		regpage.clickContinue();
		
		logger.info("Validating expected message...");
		String confmMsg = regpage.getConfirmationMsg();
		
		Assert.assertEquals(confmMsg, "Your Account Has Been Created!");
		}
		catch(Exception e)
		{
			logger.error("test failed..");
			logger.debug("test failed..");
			Assert.fail();
		}
		
		logger.info("***Registration completed successfully.***");
	}
	
	
}
