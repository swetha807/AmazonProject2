package packagename.AmazonProject;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import packagename.Listeneres.Listenerlogic2;
import packagename.Utilities.Dataprovider;
import packagename.Utilities.RetryLogic;
//2 Verify login is successful with correct email and password.
@Listeners(Listenerlogic2.class)
public class Testcase2_Login_Amazon extends BaseClass
{
@Test(dataProvider="logindetails",dataProviderClass=Dataprovider.class,retryAnalyzer=RetryLogic.class)
public void withValidCredentials(String mobileno,String password) throws  EncryptedDocumentException, IOException
{
	SoftAssert sa = new SoftAssert();
	Homepage homepage=new Homepage(driver);
	homepage.hoverOverAccountandList(driver);
	homepage.signinforlogin();
	sa.assertEquals(driver.getCurrentUrl().contains("signin"), true, "Sign In page did not open");
    Reporter.log("Sign In page opened successfully", true);
    
    LoginPage loginpage=new LoginPage(driver);
    Reporter.log("Entering username/email", true);
	loginpage.username(mobileno);
	Reporter.log("Clicking Continue button", true);
	loginpage.continueButton();
	Reporter.log("Entering password", true);
	loginpage.pwd(password);
	Reporter.log("Clicking Sign In button", true);
	loginpage.signin();
	sa.assertEquals(homepage.isUserLoggedIn(), true, "User login failed");
    Reporter.log("User logged in successfully", true);

    sa.assertAll();  
}
}
