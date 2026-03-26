package packagename.Listeneres;


import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import packagename.AmazonProject.BaseClass;



import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class Listenerlogic2 implements ITestListener
{

	@Override
	public void onTestSuccess(ITestResult result) 
	{
		
		ITestListener.super.onTestSuccess(result);
		Reporter.log("Testcase is pass");
		Screenshot(result,"Pass");
		
	}

	@Override
	public void onTestFailure(ITestResult result) 
	{
		
		ITestListener.super.onTestFailure(result);
		Reporter.log("Testcase is fail");
		Screenshot(result,"Fail");
		
	}
	public void Screenshot(ITestResult result, String status)
	{
		WebDriver driver = ((BaseClass) result.getInstance()).driver;
		TakesScreenshot ts = (TakesScreenshot) driver;
		 File src = ts.getScreenshotAs(OutputType.FILE);

		  File dest = new File("D:\\project1\\AmazonProject2\\Screenshot\\" 
                  + status + "\\" + result.getName() + ".png");
         
		try {
			FileHandler.copy(src, dest);
		} 
		catch (IOException e)
		{
			
			e.printStackTrace();
		}
	}

	
}





/*
public class Listenerlogic2 implements ITestListener
{

    @Override
    public void onTestSuccess(ITestResult result) 
    {
        Reporter.log("Testcase passed - Listener");

        WebDriver driver = ((BaseClass) result.getInstance()).driver;

        takeScreenshot(driver, result.getName(), "pass");
    }

    @Override
    public void onTestFailure(ITestResult result) 
    {
        Reporter.log("Testcase failed - Listener");

        WebDriver driver = ((BaseClass) result.getInstance()).driver;

        takeScreenshot(driver, result.getName(), "fail");
    }

    
    private void takeScreenshot(WebDriver driver, String testName, String status) 
    {
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);

            File dest = new File("D:\\project1\\AmazonProject2\\Screenshot\\" + status + "\\" + testName + ".png");
            FileHandler.copy(src, dest);
        } 
        catch (IOException e) 
        {
            e.printStackTrace();
        }
    }
}
	
	
	
	
	/*@Override
	public void onTestSuccess(ITestResult result) 
	{
		
		ITestListener.super.onTestSuccess(result);
		// write logic here
		Reporter.log("Testcase is pass-Listeners");
		TakesScreenshot ts= driver;
		File c=ts.getScreenshotAs(OutputType.FILE);
		File d=new File("D:\\project1\\AmazonProject2\\Screenshot\\pass\\" + result.getName() + ".png");
		try {
			FileHandler.copy(c, d);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void onTestFailure(ITestResult result) 
	{
		
		ITestListener.super.onTestFailure(result);
		Reporter.log("Testcase is fail-Listeners");
		TakesScreenshot ts= driver;
		File c=ts.getScreenshotAs(OutputType.FILE);
		File d=new File("D:\\project1\\SeleniumProject1\\Screenshot\\fail\\one.png");
		try {
			FileHandler.copy(c, d);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	
}*/
