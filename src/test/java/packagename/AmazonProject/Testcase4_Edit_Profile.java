package packagename.AmazonProject;


import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import packagename.Listeneres.Listenerlogic2;
import packagename.Utilities.Dataprovider;
//4 Check if a user can successfully edit their profile information.

@Listeners(Listenerlogic2.class)
public class Testcase4_Edit_Profile extends BaseClass
{

 @Test(dataProvider="logindetails",dataProviderClass=Dataprovider.class)
 public void Edit_Profile(String mobileno,String password) throws InterruptedException
 {
	 SoftAssert sa = new SoftAssert();
	 Homepage h1=new Homepage(driver);
	 h1.hoverOverAccountandList(driver);
	 h1.signinforlogin();
	 
	 LoginPage loginpage=new LoginPage(driver);
	 loginpage.username(mobileno);
	 loginpage.continueButton();
	 loginpage.pwd(password);
	 loginpage.signin();
	 
	 Profileinfopage pi=new  Profileinfopage(driver);
	 pi.hoverOverAccountandList(driver);
	 pi.youraccount();
	 pi.loginsecuritybutton();
	 pi.nameeditbutton();
	 String existedName=pi.getCurrentName();
	 String expectedName = "KSwetha";
	 pi.nameofcustomer(expectedName);
	 pi.savechanges();
	 sa.assertEquals(existedName, expectedName, "Profile name was not updated");
	 Reporter.log("Successfully edited profile name",true);
	 sa.assertAll(); 
 }
 
}
