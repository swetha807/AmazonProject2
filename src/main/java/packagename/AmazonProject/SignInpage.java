package packagename.AmazonProject;


import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;


public class SignInpage 
{
	WebDriver driver;
	WebDriverWait wait;
	
	@FindBy(name="email")
	WebElement email;
	public void email(String emailid)
	{
		wait.until(ExpectedConditions.visibilityOf(email));
		email.sendKeys(emailid);
	}
	@FindBy(xpath="//input[@type='submit']")
	WebElement continueButton;
    public void continueButton() 
    {
    	wait.until(ExpectedConditions.elementToBeClickable(continueButton));
		continueButton.click();
	}
	@FindBy(xpath="//input[@class='a-button-input']")
	WebElement proceedtoCreateAccount;
	public void proceedtoCreateAccount()
	{
		wait.until(ExpectedConditions.elementToBeClickable(proceedtoCreateAccount));
		proceedtoCreateAccount.click();
	}
	@FindBy(id="ap_phone_number")
	WebElement mobilenumber;
	public void mobilenumber(String Mobilenumber)
	{
		mobilenumber.sendKeys(Mobilenumber);
	}
	
	@FindBy(id="auth-country-picker")
	WebElement countrycode;
	public void countrycode(String countryname) throws InterruptedException
	{
		wait.until(ExpectedConditions.visibilityOf(countrycode));
		Select s1=new Select(countrycode);
		s1.selectByVisibleText(countryname);
		Actions actions = new Actions(driver);
        actions.sendKeys(Keys.ENTER).perform();
	}
	@FindBy(name="customerName")
	WebElement name;
	public void name(String username)
	{
	    wait.until(ExpectedConditions.visibilityOf(name));
		name.sendKeys(username);
	}
	@FindBy(id="ap_password")
	WebElement pwd;
	public void pwd(String password)
	{
		wait.until(ExpectedConditions.visibilityOf(pwd));
		pwd.sendKeys(password);
	}
	@FindBy(id="continue")
	WebElement verifymobilenumber;
	@FindBy(xpath="//button[text()='Start Puzzle']")
	WebElement startpuzzle;
	public void verifymobilenumber() throws InterruptedException
	{
		wait.until(ExpectedConditions.elementToBeClickable(verifymobilenumber));
		verifymobilenumber.click();
		Thread.sleep(3000);
		
	}
	public void startpuzzle()
	{
		wait.until(ExpectedConditions.elementToBeClickable(startpuzzle));
		startpuzzle.click();
		
	}
	public SignInpage(WebDriver driver)
	{
		this.driver=driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
		
	}
	}
