package packagename.AmazonProject;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class BaseClass 
{
	public WebDriver driver;
    @Parameters("browser")
    
	@BeforeMethod  
	  public void launch(String nameofbrowser)
	  {
		if(nameofbrowser.equals("chrome")) 
		{
			driver=new ChromeDriver();
		}
		if(nameofbrowser.equals("edge")) 
		{
			driver=new EdgeDriver();
		}

		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.navigate().refresh();
		
	}
	@AfterMethod  
	public void quitBrowser() 
	{
		driver.quit();
	}

}
