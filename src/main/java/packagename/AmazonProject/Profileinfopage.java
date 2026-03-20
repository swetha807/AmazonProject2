package packagename.AmazonProject;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Profileinfopage 
{
	WebDriver driver;
	
	public Profileinfopage(WebDriver driver)
	{
		
		PageFactory.initElements(driver, this);
		
	}
	@FindBy(xpath="//span[@class='nav-line-2 ']")
	WebElement accountandlist;
	public void hoverOverAccountandList(WebDriver driver) 
	{
		Actions a1=new Actions(driver);
		a1.moveToElement(accountandlist).perform();
	}
	@FindBy(xpath="//span[.='Your Account']")
	WebElement youraccount;
	public void youraccount()
	{
		youraccount.click();
	}
	@FindBy(xpath="(//div[@class='a-column a-span9 a-span-last'])[2]")
	WebElement loginsecuritybutton;
    public void loginsecuritybutton() 
    {
		
    	loginsecuritybutton.click();
	}
	@FindBy(id="NAME_BUTTON")
	WebElement nameeditbutton;
	public void nameeditbutton()
	{
		nameeditbutton.click();
		
	}
	
	@FindBy(name="customerName")
	WebElement nameofcustomer;
	public String getCurrentName() 
	{
		
        return nameofcustomer.getAttribute("value");
    }
	public void nameofcustomer(String name)
	{
		
		nameofcustomer.clear();
		nameofcustomer.sendKeys(name);
	}
	
	@FindBy(xpath="//input[@class='a-button-input']")
	WebElement savechanges;
	public void savechanges() throws InterruptedException
	{
		savechanges.click();
	}
	
	}
