package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Pages.Table;

public class Tabletest {
	
	WebDriver driver;
	Table table;
	@BeforeClass
      public void start()
      {
    	  
    	  
    	  driver= new ChromeDriver();
    	  table= new Table(driver);
      }
      @Test
      public void Add_new_employee_with_valid_data() throws InterruptedException
      {
    	  
    	  table.Table_landingpage();
    	  int previous_count=table.row_count();
    	  table.add_emp();
    	  table.add_emp_details(2, "ramya");
    	  table.add_emp_details(3, "software");
    	  table.save();
    	  Thread.sleep(4000);
    	  int current_count=table.row_count();
    	  Assert.assertTrue(previous_count+1==current_count);
    	  table.assert_values_newlyadd_row(1, "ramya");
    	  table.assert_values_newlyadd_row(2, "software");
    	  
      }
      @Test
      public void Edit_existing_employee_details() throws InterruptedException
      {
    	  Add_new_employee_with_valid_data();
    	  table.edit_table_data();
   	  table.elearing_exsisting_emp_details(2);
 	  table.elearing_exsisting_emp_details(3);
 	  Thread.sleep(200);
    	  table.add_emp_details(2, "ramyak");
    	  table.add_emp_details(3, "softwarewaste");
    	  table.save();
    	  table.assert_values_newlyadd_row(1, "ramyak");
    	  table.assert_values_newlyadd_row(2, "softwarewaste"); 	  
    	  
      }
      @Test
      public void Delete_an_employee_from_the_table() throws InterruptedException
      {
    	  table.Table_landingpage();
    	  int previous_count=table.row_count();
    	  System.out.print(previous_count);
    	  table.delete();
    	  
    	  Thread.sleep(4000);
    	  int current_count=table.row_count();
    	  System.out.print(current_count);
    	  Assert.assertTrue(previous_count-1==current_count);
    	  	  
      }
      @Test
      public void Sort_employees_by_Position_column()
      {
    	  table.Table_landingpage();
    	  table.click_poisition();
    	  
      }
      
      @Test
      public void Search_employees_by_invalid_name()
      {
    	  table.Table_landingpage();
    	  table.invalid_serach();
      }
      
      @Test
      public void Search_employees_by_name()
      {
    	  table.Table_landingpage();
    	  table.valid_search();
      }
      @Test
      public void Edit_modal_opens_with_existing_employee_data()
      {
    	  table.Table_landingpage();
    	  table.row_data();
    	  
      }
      @Test
      public void Add_employee_with_duplicate_email()
      {
    	  
      }
}
