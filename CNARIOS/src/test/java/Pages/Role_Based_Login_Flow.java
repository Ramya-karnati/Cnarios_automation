package Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Role_Based_Login_Flow {
	
	WebDriver driver;
	
	public Role_Based_Login_Flow (WebDriver dr)
	{
		driver= dr;
		PageFactory.initElements(driver, this);
	}
	@FindBy(how=How.XPATH,using="//div[text()='Both fields are required.']")
	WebElement error;
	@FindBy(how=How.XPATH,using="//button[text()='Login']")
	WebElement login;
	@FindBy(how=How.XPATH,using="//button[text()='Logout']")
	WebElement logout; 
	
	public void landing_page()
	{
		driver.navigate().to("https://www.cnarios.com/challenges/login-flow#challenge");
		driver.manage().window().maximize();
	}
	public void empty_fileds_error()
	{
		login.click();
		Assert.assertTrue(error.isDisplayed());
	}
	public void user_details(String username, String password)
	{
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys(username);
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys(password);
		login.click();
		driver.findElement(By.xpath("//div[text()='Invalid username or password.']")).isDisplayed();
		
	}
	public void successful_user_details(String username, String password)
	{
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys(username);
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys(password);
		login.click();
		driver.findElement(By.xpath("//p[text()='User Dashboard']")).isDisplayed();
		List<WebElement> l= driver.findElements(By.xpath("//h5[text()='Welcome, ']//following-sibling::div"));
		String text1=l.get(0).getText();
		System.out.println("--------------------------------------------------------------------------------------------");
		System.out.print(text1);
		System.out.println("--------------------------------------------------------------------------------------------");
		String text2=l.get(1).getText();
		System.out.print(text2);		
		Assert.assertTrue(text1.contains("You are logged in as USER"));
		Assert.assertTrue(text2.contains("Explore features and enjoy the application."));
		
	}
    
	public void logout()
	{
		logout.click();
		String username=driver.findElement(By.xpath("//input[@type='text']")).getText();
		String password= driver.findElement(By.xpath("//input[@type='password']")).getText();
		System.out.print(username);
		Assert.assertEquals(username,"");
		Assert.assertEquals(password, "");
	}
}
