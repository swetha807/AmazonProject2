package packagename.AmazonProject;

import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import packagename.Listeneres.Listenerlogic2;
import packagename.Utilities.DataprovidernewuserRegistration;
import packagename.Utilities.RetryLogic;
//1.Test if a new user can successfully register.
@Listeners(Listenerlogic2.class)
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
	 s1.mobilenumber("9550361163");
	 s1.countrycode("IN +91");
	 s1.name(username);
	 s1.pwd(password); 
	 s1.verifymobilenumber();
	 Thread.sleep(3000);
	// sa.assertTrue(driver.getCurrentUrl().contains("amazon"));
	 sa.assertTrue(driver.getPageSource().toLowerCase().contains("amazon"));
     Reporter.log("Testcase1_NewUserRegister executed successfully", true);
	 sa.assertAll();
 }
 
}
