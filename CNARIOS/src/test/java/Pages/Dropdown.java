package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;


public class Dropdown {

	
	WebDriver driver;
	
	public Dropdown(WebDriver dr)
	{
		driver =dr;
		PageFactory.initElements(dr, this);
	}
	@FindBy(how=How.XPATH,using="//div[contains(@class,'MuiAutocomplete-endAdornment')]")
	WebElement dpbtn;
	@FindBy(how=How.XPATH,using="//button[@title='Clear']")
	WebElement clear;
	@FindBy(how=How.XPATH,using="//input[@type='text']")
	WebElement search;
//	@FindBy(xpath="//input[@value='jap']/following::li[@role='option']")
//	WebElement sugeestions;
	@FindBy(how=How.XPATH,using="//div[text()='No options']")
	WebElement nooption;
	@FindBy(how=How.XPATH,using="//input[@value='']")
	WebElement nu;
	public void dropdwon_landing_page()
	{
		driver.navigate().to("https://www.cnarios.com/concepts/dropdown#try-it-yourself");
		driver.manage().window().maximize();
	}
	public void dropdwonbutton()
	{
		dpbtn.click();
	}
	public void select_country_name(String country_name)
	{
		driver.findElement(By.xpath("//li[text()='"+country_name+"']")).click();
	}
	public void currency_check(String currency)
	{
		WebElement ccheck=driver.findElement(By.xpath("//h6[text()='"+currency+"']"));
		Assert.assertTrue(ccheck.isDisplayed());
		
	}
	public void clear_results()
	{
		clear.click();
	}
	public void search_text(String name)
	{
		search.sendKeys(name);
		driver.findElement(By.xpath("//input[@value='"+name+"']/following::li[@role='option']")).click();
		
	}
	public void invalid_search_text(String name)
	{
		search.sendKeys(name);
		Assert.assertTrue(nooption.isDisplayed());
		
	}
	public void notext_on_serach()
	{
	    nu.isDisplayed();
	}
}

