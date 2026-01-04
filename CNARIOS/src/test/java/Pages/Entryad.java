package Pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Entryad {
	
	WebDriver driver;
	
	public Entryad(WebDriver dr)
	{
		driver=dr;
		PageFactory.initElements(dr, this);
	}
	@FindBy(how=How.XPATH,using="//span[text()='Start your 7-day FREE trial']")
	WebElement popup_title;
	@FindBy(how=How.XPATH,using="//button[text()='Close']")
	WebElement close;
	@FindBy(how=How.XPATH,using="//input[@type='checkbox']")
	WebElement checkbox;
	@FindBy(how=How.XPATH,using="//button[text()='Start Free Trial']")
	WebElement freetrail;
	@FindBy(how=How.XPATH,using="//div[text()='StreamFlix']")
	WebElement streamfix;
	@FindBy(how=How.XPATH,using="(//div[contains(@class,'MuiPaper-root')])[10]")
	WebElement modal;
	
	
	public void Enrtyad_landing_page() throws InterruptedException
	{
		driver.navigate().to("https://www.cnarios.com/concepts/entryad#try-it-yourself");
		driver.manage().window().maximize();
		Thread.sleep(3000);
	}
	public void Entryad_popup_title()
	{
		Assert.assertTrue(popup_title.isDisplayed());
		String text=driver.findElement(By.xpath("(//p[contains(@class,'MuiTypography-root')])[12]")).getText();
		Assert.assertTrue(text.contains("Unlimited movies"));
		Assert.assertTrue(close.isDisplayed());
	}
	
	public void close_click()
	{
		checkbox.click();
		
		//int pcount = driver.findElements(By.xpath("//button[text()='Close']")).size();
		
		close.click();
		driver.navigate().refresh();
		int acount = driver.findElements(By.xpath("//button[text()='Close']")).size();
		
		System.out.print(acount+":size");
		Assert.assertTrue(acount==0);	
		
	}
	
	public void freetrail()
	{
		freetrail.click();
		driver.switchTo().alert().accept();
		Assert.assertTrue(streamfix.isDisplayed());
		
	}
	public void newwindow_notshowing_popip()
	{
		 int count=driver.findElements(By.xpath("(//div[contains(@class,'MuiPaper-root')])[10]")).size();
		 
		 Assert.assertTrue(count==0);
		
	}
}

