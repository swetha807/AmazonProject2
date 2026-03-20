package packagename.AmazonProject;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage
{
	WebDriver driver;
	
	public ProductPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//span[@id='nav-cart-count']")
	WebElement cartCount;
	 public String getCartCount() 
	 {
	        return cartCount.getText();
	    }
	@FindBy(id="add-to-cart-button")
	WebElement addtocart;
	public void addtocart()
	{
		addtocart.click();
	}
	@FindBy(name="proceedToRetailCheckout")
	WebElement proceedtobuy;
	public void proceedtobuy()
	{
		proceedtobuy.click();
	}

}
