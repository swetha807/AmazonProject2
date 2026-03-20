package packagename.AmazonProject;

import java.util.concurrent.TimeoutException;

import org.testng.Reporter;
import org.testng.annotations.Test;

import packagename.Utilities.Dataprovider;
//14 Go to orders page and click on your last ordered product and give 5 star ratings

public class Testcase14_RatingLastOderProduct extends BaseClass 
{

    @Test(dataProvider = "logindetails", dataProviderClass = Dataprovider.class)
    public void ratingLastOderedProduct(String mobileNo, String password) throws InterruptedException, TimeoutException {

        // --- login ---
        Homepage home = new Homepage(driver);
        home.hoverOverAccountandList(driver);
        home.signinforlogin();
        
        LoginPage loginPage = new LoginPage(driver);
        loginPage.username(mobileNo);
        loginPage.continueButton();
        loginPage.pwd(password);
        loginPage.signin();
          
        home.yourorders();
        //home.past3mnthsbuttondropdown(driver);
        home.lastpurchasedyear("2024");
        home.viewyouritem();
        
        home.productreviewbutton();
        
        Reporter.log("im able to click on productreview", true);

          
        }
    }
