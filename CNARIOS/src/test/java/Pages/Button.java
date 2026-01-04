package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Button {

   WebDriver driver;
   Actions a;
   
   public Button(WebDriver dr)
   {
	   driver= dr;
	   PageFactory.initElements(driver,this);
	    a = new Actions(driver);
   }
   
   @FindBy(how=How.XPATH,using="//span[@aria-label='Follow']")
   WebElement followbt;
   @FindBy(how=How.XPATH,using="//span[@aria-label='Unfollow']")
   WebElement unfollowbt;
   @FindBy(how=How.XPATH,using="//button[text()='Processing...']")
   WebElement processincheck;
  // @FindBy(how=How.XPATH,using="//div[contains(@class,'Tooltip')]")
   //WebElement tooltip;

 

   public void goto_button_page()
   {
	   driver.navigate().to("https://www.cnarios.com/explore/button#try-it-yourself");
	   
   }
   public void click_follow() throws InterruptedException
   {
	   Assert.assertTrue(followbt.isDisplayed());
	   a.moveToElement(followbt).perform();
	   WebElement tooltip= driver.findElement(By.xpath("(//div[contains(@class,'Tooltip')])[2]"));
	   
	   Assert.assertTrue(tooltip.getText().contains("Follow"));
	
	   followbt.click();
	   Thread.sleep(2000);
	   Assert.assertTrue(processincheck.isDisplayed());
	   
   }
   public void checck_following() throws InterruptedException
   {
	   Thread.sleep(5000);
	   Assert.assertTrue(unfollowbt.isDisplayed());
   }
  

  
}
