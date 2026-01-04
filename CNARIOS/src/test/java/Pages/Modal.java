package Pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Modal {
       WebDriver  Driver;
  Actions a;
      
       public Modal(WebDriver dr) 
       {
    	   Driver= dr;
    	   PageFactory.initElements(dr, this);
    	 	a= new Actions(Driver);
       }
       @FindBy(how=How.XPATH,using="//button[text()='Delete Item']")
       WebElement delbutton;
       @FindBy(how=How.XPATH,using="(//p[contains(@class,'MuiTypography-root')])[4]")
       WebElement modal_msg_check;
       @FindBy(how=How.XPATH,using="//button[text()='Cancel']")
       WebElement cancel_modal;
       @FindBy(how=How.XPATH,using="//h5[text()='Item: Learn Automation']")
       WebElement cancel_after_defaultpage_check;
       @FindBy(how=How.XPATH,using=" //button[text()='Delete']")
       WebElement modal_delete;
       @FindBy(how=How.XPATH,using="//h5[text()='Item has been deleted.']")
       WebElement delete_after_defaultpage_check;
     
    
     
       public void modal_landing_page()
       {
    	   Driver.navigate().to("https://www.cnarios.com/concepts/modal#try-it-yourself");
       }
       public void click_delete_button()
       
       {
    	   delbutton.click();
       }
       public void modal_verf()
       {
    	   Assert.assertTrue(modal_msg_check.isDisplayed());
    	   
       }
       public void modal_cancel()
       {
    	   
    	   cancel_modal.click();
    	   Assert.assertTrue(cancel_after_defaultpage_check.isDisplayed());
    	  
       }
     
       
       public void modal_delete()
       {
    	   modal_delete.click();
    	   Assert.assertTrue(delete_after_defaultpage_check.isDisplayed());
    	  
       }
       public void esc()
       {
    	   a.sendKeys(Keys.ESCAPE).perform();
    	   Assert.assertTrue(cancel_after_defaultpage_check.isDisplayed());
       }
}
