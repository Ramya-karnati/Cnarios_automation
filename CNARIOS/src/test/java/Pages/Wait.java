package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Wait {
	
	WebDriver driver;
	
	public Wait(WebDriver dr)
	{
		driver=dr;
		PageFactory.initElements(dr, this);
	}
	@FindBy(how=How.XPATH,using="//button[text()='Add to Cart']")
	WebElement addtocart;
	@FindBy(how=How.XPATH,using="//div[text()='Item successfully added to cart!']")
	WebElement itemsuccessfully_added_toast_mesg;
	@FindBy(how=How.XPATH,using="//button[@title='Close']")
	WebElement toast_close;
	
	
	public void Wait_landingpage()
	{
		driver.navigate().to("https://www.cnarios.com/concepts/wait#try-it-yourself");
		driver.manage().window().maximize();
	}

	public void adto_cart()
	{
		addtocart.click();
	}
	public void itemsuccessfully_added_toast_mesg()
	
	{
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(6));
		wait.until(driver->itemsuccessfully_added_toast_mesg.isDisplayed());
		Assert.assertTrue(itemsuccessfully_added_toast_mesg.isDisplayed());
	}
	public void toast_close()
	{
		toast_close.click();
		int count= driver.findElements(By.xpath("//button[@title='Close']")).size();
		Assert.assertTrue(count==0);
		
	}
}
