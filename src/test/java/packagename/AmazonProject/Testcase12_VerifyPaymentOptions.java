package packagename.AmazonProject;

import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import packagename.Listeneres.Listenerlogic2;
import packagename.Utilities.Dataprovider;
//12 Check if user is able to select each payment method
@Listeners(Listenerlogic2.class)
public class Testcase12_VerifyPaymentOptions extends BaseClass 
{

    @Test(dataProvider = "logindetails", dataProviderClass = Dataprovider.class)
    public void verifyAllPaymentMethodsSelectable(String mobileNo, String password) throws InterruptedException {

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
        
        //sr.selectCategory("Bata");
    
        //sr.sortDropdown("Price: Low to High");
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
       

        PaymentPage payment = new PaymentPage(driver);

       
        //String[] paymentOptions = {"Credit Card", "Net Banking", "UPI", "Cash on Delivery", "Amazon Pay Balance"};

       
           
          //payment.selectPaymentByName("Credit Card", "343", null, null); // CVV for card
          //payment.selectPaymentByName("Net Banking", null, "HDFC Bank", null);
          payment.selectPaymentByName("UPI", null, null, "9550361163@ybl");
         // payment.selectPaymentByName("Cash on Delivery", null, null, null);
            

           
            payment.clickUseThisPayment();
          
            Reporter.log("Payment method selected", true);
          
        }
    }
