package packagename.AmazonProject;


import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import packagename.Listeneres.Listenerlogic2;
import packagename.Utilities.Dataprovider;
//6 Verify that searching with filters (e.g., category, price range) yields
//accurate results
@Listeners(Listenerlogic2.class)
public class Testcase6_SearchingProduct_withFilters extends BaseClass
{

 @Test(dataProvider="logindetails",dataProviderClass=Dataprovider.class)
 public void SearchingProduct_withFilters(String mobileno,String password) throws InterruptedException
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
	 
	 
	 SearchResult sr=new SearchResult(driver);
	 sr.search("shoe");
	 sr.selectCategory1("office");
	 sa.assertEquals(driver.getCurrentUrl().contains("shoe+office"), true);
	 sr.selectCategory("Bata");
	
	 sa.assertEquals(sr.checkProductnames("Bata"), true);
	 Reporter.log("filters working correctly", true);
	 sa.assertAll(); 
	 
	 
	 /*sr.clickonoffice();
	 Thread.sleep(3000);
	 sr.clickonbbata();
	 Thread.sleep(3000);*/
	 
	 
	 
 }
 
}
