package packagename.AmazonProject;


import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import packagename.Utilities.Dataprovider;
//5 Test searching for products using its name like shoe
public class Testcase5_SearchingProduct extends BaseClass
{

 @Test(dataProvider="logindetails",dataProviderClass=Dataprovider.class)
 public void SearchingProduct(String mobileno,String password) throws InterruptedException
 {
	 
	 driver.navigate().refresh();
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
	 Assert.assertEquals(driver.getCurrentUrl().contains("shoe"), true);
	 Reporter.log("Search for 'shoe' successful,",true);
 }
 
}
