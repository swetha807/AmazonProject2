package packagename.AmazonProject;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage 
{
	WebDriver driver;
	
	public LoginPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		
	}
	@FindBy(name="email")
	WebElement email;
	public void username(String mobileno)
	{
		email.sendKeys(mobileno);
	}
	@FindBy(xpath="//input[@type='submit']")
	WebElement continueButton;
    public void continueButton() 
    {
		
		continueButton.click();
	}
	@FindBy(xpath="//input[@type='password']")
	WebElement pwd;
	public void pwd(String password)
	{
		pwd.sendKeys(password);
	}@FindBy(id="signInSubmit")
	WebElement signin;
	public void signin()
	{
		signin.click();
	}
	
	}
