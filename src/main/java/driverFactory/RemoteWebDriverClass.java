package driverFactory;

import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;

public class RemoteWebDriverClass 
{
    static WebDriver driver;
    Capabilities capabilities;
    String host="localhost";
	@SuppressWarnings("deprecation")
	public WebDriver initBrowser(String browser) throws MalformedURLException
	{
		if(browser.equals("Chrome"))
		{
			 capabilities = new ChromeOptions();
		}
		
		else if(browser.equals("Firefox"))
		{
			capabilities=new FirefoxOptions();
		}
		if(System.getProperty("HUB_HOST")!=null)
		{
			host=System.getProperty("HUB_HOST");
		}
		driver =new RemoteWebDriver(new URL("http://"+host+":4444/"),capabilities);
		return driver;	   
	}
	
	public static WebDriver getDriver()
	{
		if (driver == null) {
            throw new IllegalStateException("Driver is not initialized. Call initBrowser() first.");
        }
		return driver;
	}


}
