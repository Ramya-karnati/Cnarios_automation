package Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Table {
        WebDriver driver;
        
        public Table(WebDriver dr)
        {
        	driver = dr;
        	PageFactory.initElements(driver, this);
        }
        @FindBy(how=How.XPATH,using="//button[text()='Add Employee']")
        WebElement add_emp;
        @FindBy(how=How.XPATH,using="//button[text()='Save']")
        WebElement save;
        @FindBy(xpath="//table/tbody/tr[last()]//button")
        WebElement Edit;
        @FindBy(xpath="//table/tbody/tr[1]//button")
        WebElement first_Edit;
        @FindBy(xpath="//table/tbody/tr[last()]/td//button[2]")
        WebElement Delete;
        @FindBy(xpath="//div[text()='Position']")
        WebElement position;
        @FindBy(xpath="//label/following-sibling::div/input")
        WebElement search;
      
        public void Table_landingpage() {
        	
        	driver.navigate().to("https://www.cnarios.com/concepts/table#try-it-yourself");
        	driver.manage().window().maximize();
        }
        public void add_emp()
        {
        	add_emp.click();
        }
        
        public int row_count()
        {
        int count=driver.findElements(By.xpath("//tr[contains(@class,'MuiTableRow-root')]")).size();
		return count;
        
        }
        public void add_emp_details(int number, String value)
        {
        	driver.findElement(By.xpath("(//input[@type='text'])["+number+"]")).sendKeys(value);
        	
        }
        public void save()
        {
        	save.click();
        }
       
        public void assert_values_newlyadd_row(int number,String value)
        {
        	String text=driver.findElement(By.xpath("//tbody/tr[last()]/td["+number+"]")).getText();
        	System.out.print(text);
        	Assert.assertEquals(value,text);
        	
        }
       public void edit_table_data()
       {
    	   Edit.click();
       }
       public void elearing_exsisting_emp_details(int number)
       {
       	driver.findElement(By.xpath("(//input[@type='text'])["+number+"]")).clear();
       	
       }
       public void delete()
       {
    	   Delete.click();
       }
       
       public void click_poisition()
       {
    	   position.click();
    	   List<WebElement> ele = driver.findElements(By.xpath("//table/tbody/tr/td[2]"));
           for(int i=0; i<ele.size()-1;i++)
           {
        	   char a=ele.get(i).getText().toLowerCase().charAt(0);
        	   char b=ele.get(i+1).getText().toLowerCase().charAt(0);
        	   Assert.assertTrue(a<=b);    	   
           }
       }
       
       public void invalid_serach()
       {
    	   search.sendKeys("ramya");
    	   WebElement verification_invalid_search=driver.findElement(By.xpath("//div[text()='No data found']"));
    	   Assert.assertTrue(verification_invalid_search.isDisplayed());
       }
       
       public void valid_search()
       {
    	   search.sendKeys("Al");
    	   List<WebElement> ele = driver.findElements(By.xpath("//table/tbody/tr"));
    	   
    	   for(int i=0; i<ele.size();i++)
           {
        	     Assert.assertTrue(ele.get(i).getText().toLowerCase().contains("al"));	   
           }
    	   
    
       }
       
       
	
       public void row_data()
       {
    	   List<WebElement> ele = driver.findElements(By.xpath("//table/tbody/tr[1]/td"));
    	   
    	   String name=ele.get(0).getText();
    	   String position =ele.get(1).getText();
    	   String Department =ele.get(2).getText();
    	   String Location= ele.get(3).getText();
    	   String Email =ele.get(4).getText();
    	   first_Edit.click();
    	  String  name2 = driver.findElement(By.xpath("//span[text()='Name']/ancestor::fieldset/preceding-sibling::input")).getAttribute("value");
    	  String  position2 = driver.findElement(By.xpath("//span[text()='Position']/ancestor::fieldset/preceding-sibling::input")).getAttribute("value");
    	  String  Department2 = driver.findElement(By.xpath("//span[text()='Department']/ancestor::fieldset/preceding-sibling::input")).getAttribute("value");
    	  String  Location2 = driver.findElement(By.xpath("//span[text()='Location']/ancestor::fieldset/preceding-sibling::input")).getAttribute("value");
    	  String  Email2 = driver.findElement(By.xpath("//span[text()='Email']/ancestor::fieldset/preceding-sibling::input")).getAttribute("value");
    	Assert.assertEquals(name, name2);
    	Assert.assertEquals(position, position2);
    	Assert.assertEquals(Department, Department2);
    	Assert.assertEquals(Location, Location2);
    	Assert.assertEquals(Email, Email2);
    	   
      	   
       }
      
      
       
}


