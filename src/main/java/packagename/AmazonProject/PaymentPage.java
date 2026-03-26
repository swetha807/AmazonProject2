package packagename.AmazonProject;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PaymentPage 
{

    WebDriver driver;
    WebDriverWait wait;
   

    @FindBy(xpath = "//div[@class='a-box-inner']/div")
    WebElement paymentContainer;

    @FindBy(xpath = "//input[@id='field']")
    WebElement cvvInput;

    @FindBy(xpath = "(//div[@class='a-section a-spacing-none pmts-inline-field-block'])[1]/input[@placeholder='Enter UPI ID']")
    WebElement upiInput;

    @FindBy(xpath = "(//div[@class='a-section a-spacing-none pmts-inline-field-block'])[2]")
    WebElement verifyButton;

    @FindBy(xpath = "(//span[@class='a-button-inner'])[1]")
    WebElement useThisPaymentButton;

    @FindBy(xpath = "(//span[@class='a-button-inner'])[3]")
    WebElement chooseBankDropdown;

    @FindBy(xpath = "//div[@class='a-popover-wrapper']/div/ul/li")
    List<WebElement> bankOptions;
    public void selectPaymentByName(String paymentName, String cvv, String bankName, String upiId) throws InterruptedException {
        List<WebElement> methods = paymentContainer.findElements(By.xpath("//div[@class='a-box-inner']/div/div"));
        boolean found = false;

        for (int i = 0; i < methods.size(); i++) {
            WebElement method = methods.get(i);
            if (method.getText().toLowerCase().contains(paymentName.toLowerCase())) 
            {
                method.click();
                found = true;

            if (paymentName.equalsIgnoreCase("Credit Card")) 
            {
                    enterCreditCardDetails(cvv);
                } 
            else if (paymentName.equalsIgnoreCase("Net Banking")) 
                {
                    selectBank(bankName);
                } 
            else if (paymentName.equalsIgnoreCase("UPI")) 
                {
                    enterUPI(upiId);
                }

                break; // stop once found
            }
        }

        if (!found) 
        {
            throw new RuntimeException("Payment method not found: " + paymentName);
        }
    }

    public void enterCreditCardDetails(String cvv) 
    {
        cvvInput.clear();
        cvvInput.sendKeys(cvv);
    }

    public void selectBank(String bankName) 
    {
        chooseBankDropdown.click();
        for (int i = 0; i < bankOptions.size(); i++) 
        {
            WebElement bank = bankOptions.get(i);
            if (bank.getText().equalsIgnoreCase(bankName)) 
            {
                bank.click();
                return;
            }
        }
        throw new RuntimeException("Bank not found: " + bankName);
    }

    public void enterUPI(String upiId) throws InterruptedException 
    {
        upiInput.clear();
        upiInput.sendKeys(upiId);
        verifyButton.click();
        wait.until(ExpectedConditions.elementToBeClickable(useThisPaymentButton));
      
    }
    
    public void clickUseThisPayment() throws InterruptedException
    {
    	wait.until(ExpectedConditions.elementToBeClickable(useThisPaymentButton));
        useThisPaymentButton.click();
        
    }
    public PaymentPage(WebDriver driver) 
    {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

}