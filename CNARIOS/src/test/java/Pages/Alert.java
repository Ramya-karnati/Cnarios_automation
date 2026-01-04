package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;import org.testng.annotations.Test;

public class Alert {

	WebDriver driver;
	
	public Alert(WebDriver dr) 
	{
		driver = dr;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(how=How.XPATH,using="//button[text()='Delete']")
	WebElement delete;
	@FindBy(how=How.XPATH,using="//div[text()='Item deleted successfully']")
	WebElement accept_check;
	@FindBy(how=How.XPATH,using="//div[text()='Deletion cancelled']")
	WebElement dismiss_check;
	@FindBy(how=How.XPATH,using="//span[text()='📘 Learn React Testing']")
	WebElement before_delete_text;
	
	public void alert_landingpage()
	{
		driver.navigate().to("https://www.cnarios.com/concepts/alert#try-it-yourself");
		driver.manage().window().maximize();
	}
	public void delete()
	{
		delete.click();
		
	}
	public void accept_alert()
	{
		driver.switchTo().alert().accept();
		Assert.assertTrue(accept_check.isDisplayed());
	}
	public void dismiss_alert()
	{
		driver.switchTo().alert().dismiss();;
		Assert.assertTrue(dismiss_check.isDisplayed());
	}
	public void alert_text()
	{
		String at=driver.switchTo().alert().getText();
		Assert.assertTrue(at.equals("Are you sure you want to delete this item?"));
	}
	public void before_click_delete_text()
	
	{
		before_delete_text.isDisplayed();
	
		delete.isDisplayed();
		
	}
    public void after_click_delete_text()
	
	{
		int after_line=driver.findElements(By.xpath("//span[text()='📘 Learn React Testing']")).size();
		int after_del_button=driver.findElements(By.xpath("//button[text()='Delete']")).size();
		Assert.assertTrue(after_line==0);
		Assert.assertTrue(after_del_button==0);
	
	}
}
