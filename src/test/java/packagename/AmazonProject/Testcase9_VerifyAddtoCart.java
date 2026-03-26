package packagename.AmazonProject;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import packagename.Listeneres.Listenerlogic2;
import packagename.Utilities.Dataprovider;
//9 Verify that items can be added to the shopping cart from productpages.

@Listeners(Listenerlogic2.class)
public class Testcase9_VerifyAddtoCart extends BaseClass
{

 @Test(dataProvider="logindetails",dataProviderClass=Dataprovider.class)
 public void VerifyAddtoCart(String mobileno,String password) throws InterruptedException
 {
	 
	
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
	 Thread.sleep(1000);
	 sr.selectCategory("Bata");
	 Thread.sleep(1000);
	 sr.sortDropdown("Price: Low to High");
	 Thread.sleep(1000);
	
     sr.searchresult();
     ProductPage p1=new ProductPage(driver);
	 p1.addtocart();
	 Assert.assertEquals(p1.getCartCount(), "1", "Product was NOT added to cart");
     Reporter.log("Product added to cart successfully", true);
	
	 
 }
 
}
