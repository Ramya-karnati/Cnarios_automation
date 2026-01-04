package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Pages.Checkbox;

public class checktest {
      WebDriver driver;
      Checkbox checkbox;
      @BeforeClass
      public void start()
      {
    	  driver = new ChromeDriver();
    	  checkbox= new Checkbox(driver);
      }
      
      @Test
      public void checbox_add_scenario()
      {
    	  checkbox.checkbox_page();
    	  checkbox.click_set_preference();
    	  checkbox.click_checkboxes("Science");
    	  checkbox.done();
    	  checkbox.click_set_preference();
    	  checkbox.click_checkboxes("Science");
    	  checkbox.click_checkboxes("Sports");
    	  checkbox.click_checkboxes("Technology");
    	  checkbox.nooption_check();
    	  
      }
      public void checkbox_empty_secnario()
      {
    	  checkbox.checkbox_page();
    	  checkbox.click_set_preference();
    	  checkbox.click_checkboxes("Science");
    	  checkbox.click_checkboxes("Sports");
    	  checkbox.click_checkboxes("Technology");
      }
      
      
}
