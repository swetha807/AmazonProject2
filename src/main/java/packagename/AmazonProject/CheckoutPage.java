package packagename.AmazonProject;

import java.time.Duration;
import java.util.List;


import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage
{
	
	WebDriver driver;
	 WebDriverWait wait;
	public CheckoutPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	@FindBy(id="checkout-deliveryAddressPanel")
	WebElement selectAddress;
	
	public void selectAddress()
	{
		selectAddress.click();
	}
	@FindBy(xpath="//div[@class='a-row a-spacing-medium']")
	
	List<WebElement> selectdeliveryAddress;
	public void selectDeliveryAddress(int index) 
	{

	    if (selectdeliveryAddress.size() > index) {
	        WebElement address = selectdeliveryAddress.get(index);
	        address.click();
	    } else {
	        throw new RuntimeException("Address index not available");
	    }
	}
	@FindBy(xpath="(//input[@type='submit'])[2]")
	WebElement delivertothisAddress;
	
	public void delivertothisAddress()
	{
		delivertothisAddress.click();
	}
	@FindBy(xpath="//div[@class='a-box-inner']/fieldset")
	WebElement selectAmazonpaybalance;
	
	public void Amazonpaybalance()
	{
		selectAmazonpaybalance.click();
	}
	@FindBy(xpath="//input[@placeholder='Enter Code']")
	WebElement entercode;
	@FindBy(xpath="//input[@name='ppw-claimCodeApplyPressed']")
	WebElement applybutton;
	public void entercodefield() throws InterruptedException
	{
		entercode.sendKeys("DISCOUNT10");
		
		Thread.sleep(3000);
	}
	public void applybutton() throws InterruptedException
	{
		
		applybutton.click();
		Thread.sleep(3000);
	}
	
    @FindBy(xpath="//div[@class='a-box-inner']/div/div")
	
	List<WebElement> paymentmethod;
    public void paymentmethod(int paymentOption,String number,String name, String expirydate1,String expiryyear1, String cvv,String bankname,String upiId) throws InterruptedException 
    {
    	 
    	 if(paymentmethod.size() >= paymentOption) 
    	 {
    	        paymentmethod.get(paymentOption - 1).click();
    	    } 
    	 else 
    	    {
    	        throw new RuntimeException("Payment option index not available");
    	    
	    
	    }
	    

        // Call switch-case to handle extra input if required
        handlePaymentDetails(paymentOption,number,name,expirydate1,expiryyear1,cvv,bankname,upiId);
	}
	public void handlePaymentDetails(int paymentOption,String number,String name, String expirydate1,String expiryyear1, String cvv,String bankname,String upiId) throws InterruptedException 
	{
		switch(paymentOption) 
		{

		case 2: // Credit Card
            enterCreditCardDetails(number,name,expirydate1,expiryyear1,cvv);
            break;

        case 3: // Net Banking
            selectBank(bankname);
            break;

        case 4: // UPI
            enterupi(upiId);
            break;

        case 5: // Cash on Delivery
        case 6: // Amazon Pay Balance
            // Nothing extra required*/
            break;

        default:
            throw new RuntimeException("Invalid Payment Option: " + paymentOption);
       }
    }

		@FindBy(xpath="//div[@class='a-row pmts-add-cc-default-trigger']")
		WebElement addnewcard;
		@FindBy(name="ApxSecureIframe")
		WebElement frameid;
		@FindBy(name="addCreditCardNumber")
		WebElement cardnumber;
		@FindBy(xpath="//div[@class='a-column a-span8 pmts-customer-card-name-input-box a-span-last']/input[@type='text']")
		WebElement nickname;
		@FindBy(name="ppw-expirationDate_month")
		//@FindBy(xpath="//select[@name='ppw-expirationDate_month']/option")
		WebElement expirydate;
		//@FindBy(xpath="//ul[@class='a-nostyle a-list-link']")
		//WebElement expiryyeardropdown;
		@FindBy(xpath="//select[@name='ppw-expirationDate_year']/option")
		List<WebElement> expiryyearlist;
		public void selectyear(String expiryyear1) 
		{
		    for (int i = 0; i < expiryyearlist.size(); i++) 
		    {    // loop using index
		        if (expiryyearlist.get(i).getText().equalsIgnoreCase(expiryyear1))
		        { // compare text
		        	expiryyearlist.get(i).click();               // click when match found
		            return;                                    // exit the loop
		        }
		    }
		}
		@FindBy(name="ppw-widgetEvent:AddCreditCardEvent")
		WebElement continuebutton;
		@FindBy(name="apx-secure-field-addCreditCardVerificationNumber")
		WebElement frameid2;
		@FindBy(xpath="//input[@id='field']")
		WebElement cvvnumber;
		@FindBy(xpath="//span[@id='checkout-secondary-continue-button-id']")
		WebElement usethispayment;
		
		public void enterCreditCardDetails(String number,String name, String expirydate1,String expiryyear1, String cvv) throws InterruptedException
		{
			addnewcard.click();
			Thread.sleep(3000);
			
			driver.switchTo().frame(frameid);
			
			cardnumber.sendKeys(number);
			nickname.click();  // focus on the field
			String text = nickname.getAttribute("value");  // get existing text
			for(int i = 0; i < text.length(); i++) 
			{
			    nickname.sendKeys(Keys.BACK_SPACE);  // delete each character
			}
			nickname.sendKeys(name);
			Thread.sleep(3000);
			Select s1=new Select(expirydate);
			s1.selectByVisibleText(expirydate1);
			Actions actions = new Actions(driver);
	        actions.sendKeys(Keys.ENTER).perform();
			expirydate.sendKeys(expirydate1);
			
			selectyear(expiryyear1);
			continuebutton.click();
			driver.switchTo().defaultContent();
			driver.switchTo().frame(frameid2);
			cvvnumber.sendKeys(cvv);
			driver.switchTo().defaultContent();
			wait.until(ExpectedConditions.elementToBeClickable(usethispayment));
			usethispayment.click();	
			wait.until(ExpectedConditions.elementToBeClickable(usethisaddress));
			}

		

		@FindBy(xpath="(//span[@class='a-button-inner'])[1]")
		WebElement usethisaddress;
		public boolean isusethisaddressButtonDisplayed() 
		{
		    return usethisaddress.isDisplayed();
		}
		@FindBy(id="placeOrder")
		WebElement placeYourOrderButton;
		public boolean isPlaceOrderButtonDisplayed() 
		{
		    return placeYourOrderButton.isDisplayed();
		}

		@FindBy(xpath="//div[@class='a-popover-wrapper']/div/ul/li")
		List<WebElement> bankoption;
		public void selectBank(String bankname)
		{
			   for (int i = 0; i < bankoption.size(); i++) 
			    {    // loop using index
			        if (bankoption.get(i).getText().equalsIgnoreCase(bankname))
			        { // compare text
			        	bankoption.get(i).click();               // click when match found
			            return;                                    // exit the loop
			        }
			    }
		}
		@FindBy(xpath="(//div[@class='a-section a-spacing-none pmts-inline-field-block'])[1]")
		WebElement upiinput;
		public void enterupi(String upiId)
		{
			upiinput.clear();
			upiinput.sendKeys(upiId);
		}
		@FindBy(xpath="(//div[@class='a-section a-spacing-none pmts-inline-field-block'])[2]")
		WebElement verifybutton;
		public void verify()
		{
			
			verifybutton.click();
		}
}



	/*public void paymentmethod(int index) 
	{

	    if (paymentmethod.size() > index) {
	        WebElement address = paymentmethod.get(index);
	        address.click();
	    } else {
	        throw new RuntimeException("paymentmethod index not available");
	    }
	}*/
/*@FindBy(xpath="//div[@class='a-section pmts-portal-component pmts-portal-components-pp-4erARu-17']/div")
	
	List<WebElement> paymentmethod;
	public void paymentmethod(int index) 
	{

	    if (paymentmethod.size() > index) {
	        WebElement address = paymentmethod.get(index);
	        address.click();
	    } else {
	        throw new RuntimeException("paymentmethod index not available");
	    }
	}*/
	
	/*public void selectdeliveryAddress() 
	{
		selectdeliveryAddress.get(2).click();
	    }*/
		 
			
