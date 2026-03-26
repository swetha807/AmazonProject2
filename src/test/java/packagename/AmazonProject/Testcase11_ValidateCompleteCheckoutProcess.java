package packagename.AmazonProject;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import packagename.Listeneres.Listenerlogic2;
import packagename.Utilities.Dataprovider;
//11 Validate the entire checkout process, including address selection,payment method selection, and order review.
@Listeners(Listenerlogic2.class)
public class Testcase11_ValidateCompleteCheckoutProcess extends BaseClass
{

 @Test(dataProvider="logindetails",dataProviderClass=Dataprovider.class)
 public void ValidateCheckoutProcess(String mobileno,String password) throws InterruptedException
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
	 //sr.selectCategory("Bata");
	 //sr.sortDropdown("Price: Low to High");
	 sr.searchresult();
     ProductPage p1=new ProductPage(driver);
	 p1.addtocart();
	 
	 
	 CartPage cp = new CartPage(driver);
	 cp.openCart();
	    
     p1.proceedtobuy();
    
     CheckoutPage cp1=new CheckoutPage(driver);
     cp1.selectAddress();
     cp1.selectDeliveryAddress(2);
    
     cp1.delivertothisAddress();
     
     cp1.paymentmethod(2,"4974013911164645", "swetha", "02","2028","343",null,null);
     
    
     Assert.assertTrue(cp1.isusethisaddressButtonDisplayed(),
             "Checkout Failed - usethisaddressButton not displayed");
     
     Reporter.log("Test Completed Successfully", true);
    
     }
 
}
