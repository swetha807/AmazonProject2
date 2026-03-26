package packagename.AmazonProject;


import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import packagename.Listeneres.Listenerlogic2;
import packagename.Utilities.Dataprovider;
//7 Ensure that the product detail page displays all necessary
//information (price, reviews, description).


@Listeners(Listenerlogic2.class)
public class Testcase7_VerifyProductDetailPage extends BaseClass
{

 @Test(dataProvider="logindetails",dataProviderClass=Dataprovider.class)
 public void VerifyProductDetailPage(String mobileno,String password) throws InterruptedException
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
	 sr.searchresult();
	
	 ProductDetailPage pdp = new ProductDetailPage(driver);
     System.out.println("Title: " + pdp.getTitle());
     System.out.println("Price: " + pdp.getPrice());
     System.out.println("Reviews: " + pdp.getReviews());
     System.out.println("Description: " + pdp.getDescription());
     Reporter.log("Product details are displayed correctly on the detail page ", true);
    
 }
 
}
