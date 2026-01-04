package Pages;

import static org.testng.Assert.assertTrue;

import java.util.Set;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Multiwindow {
	
	WebDriver driver;
	
	public Multiwindow(WebDriver dr)
	{
		driver=dr;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(how=How.XPATH,using="//li[text()='Learn about Button']")
	WebElement learn_link;
	@FindBy(how=How.XPATH,using="//li[text()='Learn about Time Picker']")
	WebElement time_picker_link;
	@FindBy(how=How.XPATH,using="//h1[text()='Button']")
	WebElement button_check;
	@FindBy(how=How.XPATH,using="//h1[text()='Timepicker']")
	WebElement timepicker_check;
	
	public void multiwindow_landingpage()
	
	{
		driver.navigate().to("https://www.cnarios.com/concepts/multiwindow#try-it-yourself");
		driver.manage().window().maximize();
	}
	
	public void click_learn_about_link()
	{
		//int previous_count=driver.getWindowHandles().size();
		learn_link.click();
		//int post_count=driver.getWindowHandles().size();
		Object[] Windows= driver.getWindowHandles().toArray();
		driver.switchTo().window((String)Windows[1]);
		String Url= driver.getCurrentUrl();
		Assert.assertTrue(Url.contains("concepts/button"));
		Assert.assertTrue(button_check.isDisplayed());
		
	}
	//@SuppressWarnings("unchecked")
	public void click_tiime_picker_link()
	{
		time_picker_link.click();
		Object[] window=driver.getWindowHandles().toArray();
		Dimension dimensions=driver.manage().window().getSize();
		System.out.print(dimensions);
		int width = dimensions.getWidth();
		int height = dimensions.getHeight();
		Assert.assertTrue(width == 1552 && height == 832, "Window size is not 1552x832");
		driver.switchTo().window((String) window[1]);
		Assert.assertTrue(timepicker_check.isDisplayed());		
		
	}
	public void click_broken_link()
	{
		
		
	}
	

}
