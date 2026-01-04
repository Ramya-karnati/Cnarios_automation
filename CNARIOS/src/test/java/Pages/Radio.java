package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Radio {
	
	WebDriver driver;
	
	public Radio(WebDriver dr)
	{
		driver= dr;
		PageFactory.initElements(driver, this);
	}
	@FindBy(how=How.XPATH,using="//button[text()='Submit']")
	WebElement submit;
	@FindBy(how=How.XPATH,using="//h6[text()='3']")
	WebElement  partial_score;
	@FindBy(how=How.XPATH,using="//h6[text()='4']")
	WebElement  all_correct_score;
	
	@FindBy(how=How.XPATH,using="//h5[text()='Pass 🎉']")
	WebElement pass_status_check;
      public void radio_landingpage()
      {
    	  driver.navigate().to("https://www.cnarios.com/concepts/radio#try-it-yourself");    
    	  driver.manage().window().maximize();
      }
      public void radiobutton_click(int number)
      {
    	  driver.findElement(By.xpath("(//input[@type='radio'])["+number+"]")).click();
    	
      }
      public void submit_button()
      {
    	  submit.click();
      }
      public void partial_score_check()
      {
    	  Assert.assertTrue(partial_score.isDisplayed());
      }
      public void all_score_check()
      {
    	  Assert.assertTrue(all_correct_score.isDisplayed());
      }
      
      public void pass_check()
      {
    	  Assert.assertTrue(pass_status_check.isDisplayed());
      }
}
