package packagename.AmazonProject;


import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchResult 
{
	WebDriver driver;
	
	@FindBy(id="twotabsearchtextbox")
	WebElement search;
	public void search(String productname)
	{
		search.sendKeys(productname+Keys.ENTER);
	}
	
	@FindBy(xpath="//span[@class='rush-component']/a")
	List<WebElement> searchresult;
	public void searchresult()
	{
		searchresult.get(0).click();
		Set<String> ids = driver.getWindowHandles();
		Iterator<String> it = ids.iterator();

		String parentid = it.next();
		String childid = it.next();

		driver.switchTo().window(childid);
		
	}
	
	@FindBy(xpath = "//span[@class='a-list-item']//a")
	 List<WebElement> popularideas;
	public void selectCategory1(String catname) {
	    for (int i = 0; i < popularideas.size(); i++) {    // loop using index
	        if (popularideas.get(i).getText().equalsIgnoreCase(catname))
	        { // compare text
	        	popularideas.get(i).click();               // click when match found
	            return;                                    // exit the loop
	        }
	    }
	}
	@FindBy(xpath = "//span[@class='a-size-base a-color-base']")
	 List<WebElement> categoryList;
	public void selectCategory(String catname)
	{
		
	    for (int i = 0; i < categoryList.size(); i++) {    // loop using index
	        if (categoryList.get(i).getText().equalsIgnoreCase(catname))
	        { // compare text
	            categoryList.get(i).click();               // click when match found
	            return;                                    // exit the loop
	        }
	    }
	}
	@FindBy(xpath="//span[@class='a-size-base a-color-base puis-bold-weight-text']")
	List<WebElement> products;
	public boolean checkProductnames(String productname)
	{
	    int count = Math.min(5, products.size()); // check only first 5 products

	    for (int i = 0; i < count; i++) 
	    {
	        String name = products.get(i).getText().toLowerCase();
	       
	        if (!name.contains("bata"))
	        {
	            return false; 
	        }
	    }
	    return true;
	}
	
	@FindBy(xpath="//select[@id='s-result-sort-select']")
	WebElement sortDropdown;
	public void sortDropdown(String option) throws InterruptedException
	{
		
		Select s1=new Select(sortDropdown);
		s1.selectByVisibleText(option);
		Actions actions = new Actions(driver);
        actions.sendKeys(Keys.ENTER).perform();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
 	   wait.until(ExpectedConditions.visibilityOfAllElements(sortDropdown));
	   
	}
	@FindBy(xpath="//span[@class='a-price-whole']")
	List<WebElement> prices;
	public boolean verifyLowToHigh() 
	{
	    int count = Math.min(3, prices.size());

	    for (int i = 0; i < count - 1; i++) 
	    {
	        int current = Integer.valueOf(prices.get(i).getText().replaceAll("[^0-9]", ""));
	        int next = Integer.valueOf(prices.get(i + 1).getText().replaceAll("[^0-9]", ""));

	        System.out.println(current);
	        System.out.println(next);

	        if (current > next) 
	        {
	            return false;
	        }
	    }
	    return true;
	}
	public SearchResult(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
}
