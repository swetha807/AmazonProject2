package packagename.AmazonProject;

import java.time.Duration;



import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;


//15 Reach till cart page without login in amazon application


public class Testcase15_CartWithoutLogin extends BaseClass
{

 @Test()
 public void reachCartWithoutLogin() throws InterruptedException
 { 
	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	 SearchResult sr=new SearchResult(driver);
	 sr.search("shoe");
	 sr.searchresult();
	 ProductPage p1=new ProductPage(driver);
	 p1.addtocart();
	 Assert.assertEquals(p1.getCartCount(), "1", "Product was NOT added to cart");
     Reporter.log("Product added to cart successfully", true);
	 
	 CartPage cp = new CartPage(driver);
	 cp.openCart();
	 wait.until(ExpectedConditions.urlContains("cart"));

     // Verify cart page opened
     String currentUrl = driver.getCurrentUrl();
     Assert.assertTrue(currentUrl.contains("cart"), "Cart page not opened!");
     Reporter.log(" Cart page reached successfully without login");
	   
 }
 
}
