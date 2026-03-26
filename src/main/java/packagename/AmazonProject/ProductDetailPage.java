package packagename.AmazonProject;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductDetailPage
{
	WebDriver driver;
	
	public ProductDetailPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	@FindBy(id = "productTitle")
    WebElement title;

    @FindBy(xpath = "//span[@class='a-price aok-align-center reinventPricePriceToPayMargin priceToPay apex-pricetopay-value']")
    WebElement price;

    @FindBy(id = "acrCustomerReviewText")
    WebElement reviews;

    @FindBy(xpath = "//div[@id='detailBullets_feature_div']")
    WebElement description;

    public String getTitle() 
    {
        return title.getText();
    }

    public String getPrice() 
    {
        return price.getText();
    }

    public String getReviews() 
    {
        return reviews.getText();
    }

    public String getDescription() 
    {
        return description.getText();
    }

}
