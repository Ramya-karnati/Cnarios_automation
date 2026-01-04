package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Timepicker {
	
	WebDriver driver;
	
	public Timepicker(WebDriver dr)
	{
		driver=dr;
		PageFactory.initElements(driver,this);
	}
         
	@FindBy(how=How.XPATH,using="//input[@type='time']")
	WebElement time;
	@FindBy(how=How.XPATH,using="//button[text()='Confirm']")
	WebElement submit;
	String meg;
	
	public void timepicker_landingpage()
	{
		driver.navigate().to("https://www.cnarios.com/concepts/timepicker#try-it-yourself");
		driver.manage().window().maximize();
	}
	public void select_time(String tim)
	{
		time.sendKeys(tim);
		submit.click();
		meg=driver.findElement(By.xpath("(//div[contains(@class,'MuiAlert-message')])[2]")).getText();	
	}
	public void successful_check(String tim)
	{
		Assert.assertTrue(meg.contains("Appointment successfully booked at "+tim));
	}
	public void beforeopening_check(String tim)
	{
		Assert.assertTrue(meg.contains("Selected time "+tim+" is outside of salon hours (09:00 to 18:00"));
	}
}
