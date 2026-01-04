package Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class E_commerce_Product_Filtering_Search{
	WebDriver driver;
	
	public E_commerce_Product_Filtering_Search(WebDriver dr)
	{
		driver= dr;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(how=How.XPATH,using="//div[@aria-haspopup='listbox']")
	WebElement list_space;
	@FindBy(how=How.XPATH,using="//li[text()='Electronics']")
	WebElement electronic;
	@FindBy(how=How.XPATH,using="(//span[contains(@class,'MuiRating-icon')]/ancestor::span)[5]")
	WebElement four_rating;
	@FindBy(how=How.XPATH,using="//input[@type='checkbox']")
	WebElement checkbox_instock;
	@FindBy(how=How.XPATH,using="//button[text()='Reset Filters']")
	WebElement reset_filters;
	
	public void landingpage()
	{
	   driver.navigate().to("https://www.cnarios.com/challenges/product-filtering#challenge");
	   driver.manage().window().maximize();
	}
	
	public void select_electronics()
	{
		list_space.click();
		electronic.click();
	}
	public void electronic_text()
	{
		int electronic_tabs_count=driver.findElements(By.xpath("//div[contains(@class,'p-3')]")).size();
		int electronics_count=driver.findElements(By.xpath("//div[contains(@class,'p-3')]/p[2][contains(text(),'Electronics')]")).size();
		Assert.assertTrue(electronic_tabs_count==electronics_count);
		
	}
	public void rating()
	{
		four_rating.click();
		int tabs_count=driver.findElements(By.xpath("//div[contains(@class,'p-3')]")).size();
		System.out.print("Tb count:"+tabs_count);
		int count=0;
		List<WebElement> text=driver.findElements(By.xpath("//p[text()=' • ⭐ ']"));
		for(int i=0; i<text.size(); i++)
		{
			String s= text.get(i).getText();
			System.out.print(s);
			String words= s.split("⭐ ")[1];
			
			if(words.equals("4")||words.equals("5"))
			{
				count++;
			}
			
		}
		System.out.print(count);
		Assert.assertEquals(tabs_count,count);
		
		
	}
	public void instock()
	{
		checkbox_instock.click();
		int tabs_count=driver.findElements(By.xpath("//div[contains(@class,'p-3')]")).size();
		int instock_count=driver.findElements(By.xpath("//span[text()='In Stock']")).size();
		Assert.assertEquals(tabs_count,instock_count);
		
	}
	public void reset_filters()
	{
		list_space.click();
		electronic.click();
		int before_tabs_count=driver.findElements(By.xpath("//div[contains(@class,'p-3')]")).size();
		reset_filters.click();
		int after_tabs_count=driver.findElements(By.xpath("//div[contains(@class,'p-3')]")).size();
		Assert.assertTrue(before_tabs_count!=after_tabs_count);
	}
	public void validating_filters()
	{
		list_space.click();
		electronic.click();
		int before_tabs_count=driver.findElements(By.xpath("//div[contains(@class,'p-3')]")).size();
	}
	
	

}
