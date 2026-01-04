package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class E_commerce_Product_Listing_Pagination {
	
	WebDriver driver;
	
	public E_commerce_Product_Listing_Pagination(WebDriver dr)
	{
		driver =dr;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(how=How.XPATH,using="//h6[text()='Microsoft Xbox Series X']/following-sibling::h6")
	WebElement product_money;
	@FindBy(how=How.XPATH,using="//h6[text()='Microsoft Xbox Series X']/following-sibling::span/span/span[contains(@class,'MuiRating-iconFilled')]")
	WebElement product_rating;
	
	
	public void E_commerce_Product_Listing_Pagination_landing_page()
	{
		driver.navigate().to("https://www.cnarios.com/challenges/product-listing-pagination");
		driver.manage().window().maximize();
	}
	public void pagination()
	{
		int Book_count=driver.findElements(By.xpath("//p[text()='Books']")).size();
		int Electronic_count=driver.findElements(By.xpath("//p[text()='Electronics']")).size();
		for(int i=2; i<=5; i++)
			
		{    
			driver.findElement(By.xpath("//button[text()='Next']")).click();
			Book_count=Book_count+driver.findElements(By.xpath("//p[text()='Books']")).size();
			Electronic_count=Electronic_count+driver.findElements(By.xpath("//p[text()='Electronics']")).size();
			
			
		}
		
		System.out.print(Electronic_count);
		Assert.assertEquals(Book_count,10);
	}
	int page_number;
	
	 public void Iterate_through_pages_until_product_is_found(String text)
	 
	 {
		 for(int i=1; i<=5; i++)
				
			{    
			 int count;
				
			   count=driver.findElements(By.xpath("//h6[text()='"+text+"']")).size();
				if(count==1)
				{
					page_number=i;
					
					break;
				}
				else
				{
					driver.findElement(By.xpath("//button[text()='Next']")).click();
					
				}
				
				
			}
		 String product_name= driver.findElement(By.xpath("//h6[text()='"+text+"']")).getText();
		 Assert.assertEquals(product_name, "Microsoft Xbox Series X");
		 String product_catrgory = driver.findElement(By.xpath("//h6[text()='"+text+"']/following-sibling::p")).getText();
		 Assert.assertEquals(product_catrgory, "Category: Electronics");
		 String product_money = driver.findElement(By.xpath("//h6[text()='"+text+"']/following-sibling::h6")).getText();
				 Assert.assertEquals(product_money, "$499.99");
	int stars_count=driver.findElements(By.xpath("//h6[text()='Microsoft Xbox Series X']/following-sibling::span/span/span[contains(@class,'MuiRating-iconFilled')]")).size();
			Assert.assertEquals(stars_count, 4);
		 System.out.print(page_number);
	 
	 }
	

}
