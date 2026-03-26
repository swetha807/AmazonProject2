package packagename.AmazonProject;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;

import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import packagename.Listeneres.Listenerlogic2;
import packagename.Utilities.Dataproviderinvalidcredentials;
import packagename.Utilities.RetryLogic;
//3 Ensure login fails with incorrect email or password.
@Listeners(Listenerlogic2.class)
public class Testcase3_Login_invalidcredentials  extends BaseClass
{
	@Test(dataProvider="invalidlogindetails",dataProviderClass=Dataproviderinvalidcredentials.class,retryAnalyzer=RetryLogic.class)
	public void withInValidCredentials(String validmobileno,String invalidpassword) throws InterruptedException, EncryptedDocumentException, IOException
	{
		SoftAssert sa = new SoftAssert();
		Homepage homepage=new Homepage(driver);
		homepage.hoverOverAccountandList(driver);
		Reporter.log("Clicking Sign In", true);
		homepage.signinforlogin();
		
		LoginPage loginpage=new LoginPage(driver);
		Reporter.log("Entering valid mobile/email: " + validmobileno, true);
		loginpage.username(validmobileno);
		Reporter.log("Clicking Continue", true);
	   
		loginpage.continueButton();
		Reporter.log("Entering invalid password", true);
		loginpage.pwd(invalidpassword);
		loginpage.signin();
		sa.assertEquals(homepage.isUserLoggedIn(), false, "User should not be logged in with invalid password");
	    Reporter.log("Login failed as expected with invalid credentials", true);	
	    sa.assertAll(); 
	}
	}
