package packagename.AmazonProject;



import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class CartPage
{
	WebDriver driver;
	WebDriverWait wait;
	
	public CartPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		wait=new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	@FindBy(id="nav-cart")
	WebElement cartIcon;
	public void openCart()
	{
		cartIcon.click();
	}
	@FindBy(xpath="//span[@class='a-icon a-icon-small-add']")
	WebElement increasequantity;
	@FindBy(xpath="//span[@class='a-icon a-icon-small-remove']")
	WebElement decreasequantity;
	@FindBy(xpath="//input[@value='Delete']")
	WebElement deleteButton;

	@FindBy(xpath="//h3[@class='a-size-large a-spacing-top-base sc-your-amazon-cart-is-empty']")
	WebElement emptyCartMessage;



	public void increaseQuantity() 
	{
		increasequantity.click();
	}
	public void decreaseQuantity() 
	{
		decreasequantity.click();
	}
	public void updateQuantity() 
	{
		increasequantity.click();
	}

	public void removeItem() 
	{
		
		wait.until(ExpectedConditions.elementToBeClickable(deleteButton)).click();
	    
	}

	public boolean isCartEmpty() {
	    return emptyCartMessage.isDisplayed();
	}
	
}
