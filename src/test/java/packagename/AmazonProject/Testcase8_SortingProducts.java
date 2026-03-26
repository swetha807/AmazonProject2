package packagename.AmazonProject;


import java.time.Duration;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import packagename.Listeneres.Listenerlogic2;
import packagename.Utilities.Dataprovider;
//8 Check if products can be sorted by relevance, price, rating, etc.
@Listeners(Listenerlogic2.class)
public class Testcase8_SortingProducts extends BaseClass
{

 @Test(dataProvider="logindetails",dataProviderClass=Dataprovider.class)
 public void SortingProducts(String mobileno,String password) throws InterruptedException
 {
	 
	 Homepage h1=new Homepage(driver);
	/* h1.hoverOverAccountandList(driver);
	 h1.signinforlogin();
	 
	 LoginPage loginpage=new LoginPage(driver);
	 loginpage.username(mobileno);
	 loginpage.continueButton();
	 loginpage.pwd(password);
	 loginpage.signin();*/
	 
	 
	 SearchResult sr=new SearchResult(driver);
	 sr.search("shoe");
	 sr.selectCategory1("office");
	
	 //sr.selectCategory("Bata");
	 Thread.sleep(2000);
	 sr.sortDropdown("Price: Low to High");
	 Thread.sleep(2000);
	 boolean result=sr.verifyLowToHigh(); 
	 Assert.assertEquals(result, true, 
	         "Products are NOT sorted Low to High");
	
     Reporter.log("Products are sorted by price from Low to High successfully", true);
	 
 }
 
}
