package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Draganddrop {
           WebDriver driver;
           Actions a;
	
           
           public Draganddrop(WebDriver dr)
           {
        	   driver=dr;
        	   PageFactory.initElements(driver, this);
        	   a=new Actions(driver);
           }
         
             
           public void DD_landing_page()
           {
        	   driver.navigate().to("https://www.cnarios.com/concepts/draganddrop#try-it-yourself");
        	   driver.manage().window().maximize();
           }
           
           public void Drag_from_onestate_otherstate(String title,int destination)
           {
        	   WebElement drag_ele= driver.findElement(By.xpath("//div[text()='"+title+"']/parent::div"));
        	   WebElement drop_ele= driver.findElement(By.xpath("(//div[contains(@class,'flex-1 p-4')])[2]"));
        	   a.dragAndDrop(drag_ele,drop_ele).perform();
           }
          public void check_status(String title,String status)
          {
        	 WebElement ele= driver.findElement(By.xpath("//div[text()='"+title+"']/following-sibling::div[text()='"+status+"']"));
        	 Assert.assertTrue(ele.isDisplayed());
          }
          public void Drag_from_onestate_outside(String title,int destination)
          {
       	   WebElement drag_ele= driver.findElement(By.xpath("//div[text()='"+title+"']/parent::div"));
       	   WebElement drop_ele= driver.findElement(By.xpath("(//button[contains(@class,'MuiButtonBase-root')])[5]"));
       	   a.dragAndDrop(drag_ele,drop_ele).perform();
          }
          
         
        	  
          
}
