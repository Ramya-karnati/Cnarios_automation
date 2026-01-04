package Pages;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Link {
	
	WebDriver driver;
	
	public Link(WebDriver dr)
	{
		driver = dr;
		PageFactory.initElements(dr, this);
	}
	@FindBy(how=How.XPATH,using="//a[text()='In-page Navigation']")
	WebElement inpagenavigationlink;
	@FindBy(how=How.XPATH,using="//h3[text()='Usecases']")
	WebElement usecasetext;
	@FindBy(how=How.XPATH,using="//a[text()='External Navigation (New Tab)']")
	WebElement externalnavigationlink;
	@FindBy(how=How.XPATH,using="//button[text()='External Navigation (New Window)']")
	WebElement externalnavigationwindowlink;
	@FindBy(how=How.XPATH,using="//h1[text()='404']")
	WebElement breokenlink;
	@FindBy(how=How.XPATH,using="//a[text()='Follow Us on YouTube']")
	WebElement followuslink;
	
	

	public void link_landing_page() {
		driver.navigate().to("https://www.cnarios.com/concepts/links/#try-it-yourself");
		driver.manage().window().maximize();
	}
    public void in_page_navigationlink() {
    	inpagenavigationlink.click();
    	String Url = driver.getCurrentUrl();
    	Assert.assertTrue(Url.contains("#concept"));
    	Assert.assertTrue(usecasetext.isDisplayed());
    }
    public void externalnavigationlink() throws InterruptedException {
    	externalnavigationlink.click();
    	Object[] window= driver.getWindowHandles().toArray();
    	driver.switchTo().window((String) window[1]);
    	String Url = driver.getCurrentUrl();
    	System.out.print(Url);
    	Thread.sleep(4000);
    	Assert.assertTrue(Url.contains("/concepts/button"));
    	Thread.sleep(4000);
    	Assert.assertTrue(usecasetext.isDisplayed());
    	
    }
    public void externalnavigationwindowlink() throws InterruptedException {
    	externalnavigationwindowlink.click();
    	Object[] window= driver.getWindowHandles().toArray();
    	driver.switchTo().window((String) window[1]);
    	Thread.sleep(10000);
    	String Url = driver.getCurrentUrl();
    	System.out.print("---------------------------------------------"+"");
    	System.out.print(Url);
    	System.out.print("---------------------------------------------");
    	Thread.sleep(4000);
    	Assert.assertTrue(Url.contains("/concepts/slider"));
    	Thread.sleep(4000);
    	Assert.assertTrue(usecasetext.isDisplayed());
    	
    }
    public void brokenlink() {
    	driver.navigate().to(" https://www.cnarios.com/concepts/xya");
    	Assert.assertTrue(breokenlink.isDisplayed());
    }
   
    public void followus_on_youtube()
    
    {
    	followuslink.click();
    	Object[] window= driver.getWindowHandles().toArray();
    	driver.switchTo().window((String) window[1]);
    	String Url = driver.getCurrentUrl();
    	Assert.assertTrue(Url.contains("youtube.com"));
    	
    }
}
