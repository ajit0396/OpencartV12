package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver)
	{
		super(driver);
	}
	
@FindBy(xpath="//input[@id='input-email']")
WebElement txtusername;

@FindBy(xpath="//input[@id='input-password']")
WebElement spassword;

@FindBy(xpath="//input[@value='Login']")
WebElement btnLogin;

public void setusername(String username)
{
	txtusername.sendKeys(username);
}

public void setpassword(String password)
{
	spassword.sendKeys(password);
}

public void clicklogin()
{
	btnLogin.click();
}

}
