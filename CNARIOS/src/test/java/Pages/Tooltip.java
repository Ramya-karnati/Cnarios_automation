package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Tooltip {

	    WebDriver driver;
	    Actions a;
	  
	    public  Tooltip(WebDriver dr)
	    {
	    	driver =dr;
	    	PageFactory.initElements(driver, this);
	    	a=new Actions(driver);
	    }
	    
	    @FindBy(how=How.XPATH,using="//div[text()='We’ll send updates to this email.']")
	    WebElement email_hover_text_verification; 
	    @FindBy(how=How.XPATH,using="//div[text()='Choose what you want to hear about.']")
	    WebElement Topic_hover_text_verification;
	    @FindBy(how=How.XPATH,using="//button[text()='Subscribe']")
	    WebElement subscribe;
	    @FindBy(how=How.XPATH,using="//div[text()='Fill all fields before submitting']")
          WebElement subscriber_hover_verification;
//	    @FindBy(how=How.ID,using="«r1»")
//	    WebElement emial_enter_text; 
//	  
	    @FindBy(how=How.XPATH,using="//div[text()='🎉 Subscription successful!']")
	    WebElement subscribe_success_verification;
	    //@FindBy(how=How.XPATH,using="(//label[contains(@class,'MuiFormLabel-root')])[2]")
	   // WebElement topic; 
	    @FindBy(how=How.XPATH,using="//label[text()='Topic']/..")
	    WebElement topic; 
	    //id="«r4»-label"
	  
	    public void tooltip_landingpage()
	    {
	    	driver.navigate().to("https://www.cnarios.com/concepts/tooltip#try-it-yourself");
	    	driver.manage().window().maximize();
	    }
	    public void hover_point(int number)
	    {
	    	a.moveToElement(driver.findElement(By.xpath("(//button[@tabindex='0'])["+number+"]"))).build().perform();
	    }
	    public void email_hover_text_verification()
	    {
	    	Assert.assertTrue(email_hover_text_verification.isDisplayed());
	    }
	    public void Topic_hover_text_verification()
	    {
	    	Assert.assertTrue(Topic_hover_text_verification.isDisplayed());
	    }
	    public void subscribe_disable()
	    {
	    	//a.moveToElement(subscribe).build().perform();
	    	//Assert.assertTrue(subscriber_hover_verification.isDisplayed());
	    	Assert.assertTrue(subscribe.isEnabled()==false);
	    }
	    public void subscribe()
	    {
	    	subscribe.click();
	    	Assert.assertTrue(subscribe_success_verification.isDisplayed());
	    }
	    public void details_enter(String emial, String Topic)
	    {
	    	driver.findElement(By.id("«r1»")).sendKeys(emial);
	    	driver.findElement(By.id("«r4»")).sendKeys(Topic);
	    	
	    }
	    public void email_details_enter(String emial)
	    {
	    	driver.findElement(By.id("«r1»")).sendKeys(emial);
    	
	    }
	    public void Topic_details_enter(String Topic)
	    {
	    	
	    	topic.click();
	    	driver.findElement(By.xpath("//li[text()='"+Topic+"']")).click();
	    }
	    
	    
}


