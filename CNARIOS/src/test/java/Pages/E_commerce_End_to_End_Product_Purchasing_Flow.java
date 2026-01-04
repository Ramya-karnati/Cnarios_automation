package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class E_commerce_End_to_End_Product_Purchasing_Flow {
	
	WebDriver driver;
	
	public E_commerce_End_to_End_Product_Purchasing_Flow(WebDriver dr)
	{
		driver=dr;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(how=How.XPATH, using="//h6[text()='Wireless Headphones']")
	WebElement add;
	@FindBy(how=How.XPATH, using="//h6[text()='My Shop']/following-sibling::button")
	WebElement add_cart_click; 
	
	
	public void E2E_landingpage()
	{
		driver.navigate().to("https://www.cnarios.com/challenges/product-purchasing#challenge");
		driver.manage().window().maximize();
	}
	public void click_product_addto_cart(String name)
	{
		driver.findElement(By.xpath("//h6[contains(text(),'"+name+"')]/following-sibling::div//button")).click();
		add_cart_click.click();
		String ele=driver.findElement(By.xpath("//h6[text()='text']/following-sibling::div/button")).getText();
		Assert.assertTrue(ele.contains("Wireless Headphones ($120)"));
	}
	public void adding_decresing(String name)
	{
		driver.findElement(By.xpath("//h6[contains(text(),'"+name+"')]/following-sibling::div//button")).click();
		String acount= driver.findElement(By.xpath("//div[@class='mt-auto']/div/p")).getText();
		driver.findElement(By.xpath("//div[@class='mt-auto']/div/button[2]")).click();
		String adding_count=driver.findElement(By.xpath("//div[@class='mt-auto']/div/button[2]")).getText();
		Assert.assertEquals(acount+1,adding_count);
		driver.findElement(By.xpath("//div[@class='mt-auto']/div/button[1]")).click();
		String decresing_count=driver.findElement(By.xpath("//div[@class='mt-auto']/div/button[1]")).getText();
		String dcount= driver.findElement(By.xpath("//div[@class='mt-auto']/div/p")).getText();
		Assert.assertEquals(dcount,decresing_count);		
	
	}
     
}
