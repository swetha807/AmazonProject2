package packagename.AmazonProject;


import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import packagename.Listeneres.Listenerlogic2;
import packagename.Utilities.Dataprovider;
//10 Test updating item quantities and removing items from the cart.

@Listeners(Listenerlogic2.class)
public class Testcase10_VerifyUpdateAndRemoveFromCart extends BaseClass
{

 @Test(dataProvider="logindetails",dataProviderClass=Dataprovider.class)
 public void VerifyUpdateAndRemoveFromCart(String mobileno,String password) throws InterruptedException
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
	
	// sr.selectCategory("Bata");
	 
	// sr.sortDropdown("Price: Low to High");
	
	
     sr.searchresult();
     ProductPage p1=new ProductPage(driver);
	 p1.addtocart();
	 Reporter.log("Product added to cart", true);
	 
	 CartPage cp = new CartPage(driver);
	 cp.openCart();
	    

	    // Update quantity to 2
	 cp.increaseQuantity();
	 Reporter.log("Quantity increased", true);

	 cp.decreaseQuantity();
	 Reporter.log("Quantity decreased", true);
	    // Remove item
	 cp.removeItem();
	 Reporter.log("Item removed from cart", true);

	
	
	}
	     
	   
 }
 

