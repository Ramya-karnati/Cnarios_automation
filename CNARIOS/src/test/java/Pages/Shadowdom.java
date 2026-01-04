package Pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Shadowdom {
	WebDriver driver;
	
	public Shadowdom(WebDriver dr)
	{
		driver= dr;
		PageFactory.initElements(driver, this);
	}
	@FindBy(how=How.XPATH,using="(//button[@type='button'])[4]")
	WebElement fill_form_button;
	@FindBy(how=How.XPATH,using="(//button[@type='button'])[5]")
	WebElement reset_form_button;
	public void shadowdom_landingpage()
	{
		driver.navigate().to("https://www.cnarios.com/challenges/shadow-dom-login#challenge");
		driver.manage().window().maximize();
	}
	
	public void finding_host(String user,String pass)
	{
		WebElement host= driver.findElement(By.xpath("//div[@id='shadow-root-section']"));
		
		SearchContext root= host.getShadowRoot();
		root.findElement(By.id("shadow-username")).sendKeys(user);
		root.findElement(By.id("shadow-password")).sendKeys(pass);
		root.findElement(By.id("shadow-login")).click();
	    String alertMessage = driver.switchTo().alert().getText();
	      Assert.assertTrue(alertMessage.contains(user));
	      Assert.assertTrue(alertMessage.contains(pass));
		 driver.switchTo().alert().accept();
		
		
	}
	
	public void fill_form()
	
	{
		fill_form_button.click();
        WebElement host= driver.findElement(By.xpath("//div[@id='shadow-root-section']"));
		
		SearchContext root= host.getShadowRoot();
		String text=root.findElement(By.id("shadow-username")).getAttribute("value");
		Assert.assertTrue(text.contains("tester@example.com"));
		
		
	}
public void reset_fill_form()
	
	{
		fill_form_button.click();
        WebElement host= driver.findElement(By.xpath("//div[@id='shadow-root-section']"));
		
		SearchContext root= host.getShadowRoot();
		String text=root.findElement(By.id("shadow-username")).getAttribute("value");
		Assert.assertTrue(text.contains("tester@example.com"));
		reset_form_button.click();
		 host= driver.findElement(By.xpath("//div[@id='shadow-root-section']"));
			
			 root= host.getShadowRoot();
			String text2=root.findElement(By.id("shadow-username")).getAttribute("value");
			Assert.assertTrue(text2.contains(""));
		
	}
	

}
