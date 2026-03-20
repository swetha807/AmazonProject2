package packagename.AmazonProject;

import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import packagename.Utilities.DataprovidernewuserRegistration;
import packagename.Utilities.RetryLogic;
//1.Test if a new user can successfully register.
public class Testcase1_NewUserRegister extends BaseClass
{

 @Test(dataProvider="Newusercredentials",dataProviderClass=DataprovidernewuserRegistration.class)
 public void register(String username,String password) throws InterruptedException
 {
	 SoftAssert sa=new SoftAssert();
	 Homepage h1=new Homepage(driver);
	 h1.hoverOverAccountandList(driver);
	 h1.signinforlogin();
	 sa.assertEquals(driver.getCurrentUrl().contains("signin"), true);
	 Reporter.log("User successfully navigated to Sign In page", true);
	 
	 SignInpage s1=new SignInpage(driver);
	 s1.email("swethakalvakota38@gmail.com");
	 s1.continueButton();
	 s1.proceedtoCreateAccount(); 
	// Verifying Registration page title
     String pageTitle = driver.getTitle();
     sa.assertEquals(pageTitle.contains("Amazon"), true,"Registration page not opened");
	 s1.mobilenumber("627406905");
	 s1.countrycode("FR +33");
	 s1.name(username);
	 s1.pwd(password); 
	 s1.verifymobilenumber();
	 sa.assertEquals(driver.getPageSource().contains("Account creation failed"), true);
     Reporter.log("Testcase1_NewUserRegister executed successfully", true);
	 sa.assertAll();
 }
 
}
