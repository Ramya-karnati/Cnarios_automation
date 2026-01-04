package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Exitintent {
	
	WebDriver driver;
	Actions actions;
	public Exitintent(WebDriver dr)
	{
		driver= dr;
		actions= new Actions(driver);
		PageFactory.initElements(driver, this);
	}
	@FindBy(how=How.XPATH,using="//h6[text()='Leaving so soon? Quick feedback helps!']")
	WebElement model_check;
	@FindBy(how=How.XPATH,using="//button[text()='4']")
	WebElement feedback_number;
	@FindBy(how=How.XPATH,using="//textarea[@placeholder='What made you leave today?']")
	WebElement textarea;
	@FindBy(how=How.XPATH,using="//button[text()='Send feedback']")
	WebElement submit;
			@FindBy(how=How.XPATH,using="(//button[@type='button'])[12]")
			WebElement close;
    public void exitintent_landing_page()
    {
    	
    	driver.navigate().to("https://www.cnarios.com/concepts/exitintent#try-it-yourself");
    	driver.manage().window().maximize();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    }
    
    public void wait_move_cursor()
    {
    	actions.moveByOffset(0, 0).perform();
    	Assert.assertTrue(model_check.isDisplayed());
    	
    	
    }
    public void feebeack() throws InterruptedException
    {
    	feedback_number.click();
    	textarea.sendKeys("good");
    	submit.click();
    	Thread.sleep(3000);
    	int n= driver.findElements(By.xpath("//h6[text()='Leaving so soon? Quick feedback helps!']")).size();
    	System.out.print(n);
    	Assert.assertTrue(n==0);
    	
    }
    public void close_modal()
    {
    	close.click();
    	String text= driver.findElement(By.xpath("//textarea[@placeholder='What made you leave today?']")).getAttribute("defaultValue");
    	Assert.assertTrue(text=="");
    }
    public void refresh() throws InterruptedException
    {
    	driver.navigate().refresh();
    	Thread.sleep(3000);
    	int n= driver.findElements(By.xpath("//h6[text()='Leaving so soon? Quick feedback helps!']")).size();
    	System.out.print(n);
    	Assert.assertTrue(n==0);
    	
    }
}
