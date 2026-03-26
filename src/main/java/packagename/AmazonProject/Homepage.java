package packagename.AmazonProject;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Homepage 
{
	WebDriver driver;
	WebDriverWait wait;

@FindBy(xpath="//span[@class='nav-line-2 ']")
WebElement accountandlist;
public void hoverOverAccountandList(WebDriver driver) 
{
	Actions a1=new Actions(driver);
	a1.moveToElement(accountandlist).perform();
}
@FindBy(xpath="//span[.='Sign in']")
WebElement signin;
public void signinforlogin() 
{
	
	signin.click();
}
@FindBy(id="nav-link-accountList-nav-line-1")
private WebElement accountNameElement; 
public boolean isUserLoggedIn() {
    try {
        return accountNameElement.isDisplayed();
    } catch (Exception e) {
        return false;
    }
}
@FindBy(id="nav-orders")
WebElement yourorders;
public void yourorders()
{
	yourorders.click();
	
}
@FindBy(xpath="//span[@class='a-button-inner']")
WebElement past3months;		
public void past3mnthsbuttondropdown(WebDriver driver)
{
	Actions a1=new Actions(driver);
	a1.moveToElement(past3months).perform();
}

@FindBy(xpath="//select[@name='timeFilter']/option")
List<WebElement> lastpurchased ;
public void lastpurchasedyear(String year)
{
	
	
	for (int i = 0; i <lastpurchased.size(); i++) 
    {    // loop using index
        if (lastpurchased.get(i).getText().equalsIgnoreCase(year))
        { // compare text
        	lastpurchased.get(i).click();               // click when match found
            return;                                    // exit the loop
        }
    
    }
	
}

@FindBy(xpath="(//span[@class='a-button-inner']/a)[9]")
WebElement viewyouritem;
public void viewyouritem()
{
	viewyouritem.click();
	
}
@FindBy(xpath="(//div[@class='a-box-group'])[2]/a")
WebElement productreview;
public void productreviewbutton()
{
	productreview.click();
	
}
@FindBy(xpath = "//div[@class='in-context-ryp__form-field--starRating']/span")
private List<WebElement> starRatings;

@FindBy(xpath= "(//input[@type='submit'])[2]")
private WebElement submitReview;
public boolean isRatingAvailable() 
{
    return !starRatings.isEmpty();
}

public void giveStarRating(int rating) 
{
    if (rating < 1 || rating > starRatings.size()) 
    {
        System.out.println("Invalid rating. Use 1-" + starRatings.size());
        return;
    }
    starRatings.get(rating - 1).click();
    System.out.println("Selected " + rating + " star(s).");
}
public void rateProduct(int rating) {
    if (!starRatings.isEmpty()) {
        System.out.println("Rating option available, giving " + rating + " star(s)");
        productreviewbutton();       // click review button
        giveStarRating(rating);      // select the star
        submitReview();              // submit review
        System.out.println("Review submitted successfully");
    } else 
    {
        System.out.println("Rating not available. Possibly ordered long ago.");
    }
}
public void submitReview() 
{
    submitReview.click();
}
public Homepage(WebDriver driver) 
{
	this.driver=driver;
	PageFactory.initElements(driver, this);
	this.wait=new WebDriverWait(driver, Duration.ofSeconds(10));
}


}

