package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Checkbox {
	
	WebDriver driver;
	
	public Checkbox(WebDriver dr)
	
	{
		driver= dr;
		PageFactory.initElements(driver, this);
	}
		
	@FindBy(how =How.XPATH,using ="//button[text()='Set Preferences']")
	WebElement setp;
	@FindBy(how=How.XPATH,using="//button[text()='Done']")
	WebElement done;
	@FindBy(how=How.XPATH,using ="//span[text()='Science']")
	WebElement optioncheck;
	@FindBy(how=How.XPATH,using="//p[text()='No news to display. Select categories using \"Set Preferences\".']")
	WebElement nooptionscheck;
	
	public void checkbox_page()
	{
		driver.findElement(By.xpath("https://www.cnarios.com/concepts/checkbox#try-it-yourself"));
	}
	
	public void click_set_preference()
	{
		setp.click();
	}
	public void click_checkboxes(String option)
	
	{
		driver.findElement(By.xpath("//span[text()='"+option+"']/preceding-sibling::span")).click();
	}
    public void done()
    {
    	done.click();
    	String optionchecktext= optioncheck.getText();
    	Assert.assertTrue(optionchecktext.equals("Science"));
    	
    }
    public void nooption_check()
    {
    	Assert.assertTrue(nooptionscheck.isDisplayed());
    }
    
}
