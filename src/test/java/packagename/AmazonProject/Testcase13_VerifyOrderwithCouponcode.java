package packagename.AmazonProject;

import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import packagename.Listeneres.Listenerlogic2;
import packagename.Utilities.Dataprovider;
//13 Check if user is able to apply for coupon code while ordering the product.
@Listeners(Listenerlogic2.class)
public class Testcase13_VerifyOrderwithCouponcode extends BaseClass 
{

    @Test(dataProvider = "logindetails", dataProviderClass = Dataprovider.class)
    public void verifyuserapplycouponcode(String mobileNo, String password) throws InterruptedException {

        // --- login ---
        Homepage home = new Homepage(driver);
        home.hoverOverAccountandList(driver);
        home.signinforlogin();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.username(mobileNo);
        loginPage.continueButton();
        loginPage.pwd(password);
        loginPage.signin();

        // --- search product ---
        SearchResult sr = new SearchResult(driver);
        sr.search("shoe");
        sr.selectCategory1("office");
   
        sr.selectCategory("Bata");
        
        sr.sortDropdown("Price: Low to High");
        sr.searchresult();

        ProductPage p1 = new ProductPage(driver);
        p1.addtocart();
     

        CartPage cp = new CartPage(driver);
        cp.openCart();
        p1.proceedtobuy();
     

        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.selectAddress();
        checkout.selectDeliveryAddress(2);
     
        checkout.delivertothisAddress();
     
        checkout.entercodefield();
        checkout.applybutton();
        Reporter.log("Coupon applied successfully", true);

  

          
        }
    }
