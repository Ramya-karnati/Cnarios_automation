package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Pages.Datepicker;

public class datepckertest {
	WebDriver driver;
	
	Datepicker datepicker;
	Actions a;
	
	@BeforeClass
     public void start()
     {
    	 driver= new ChromeDriver();
    	 datepicker= new Datepicker(driver);
    	a= new Actions(driver);
     }
	
	@Test
	public void valid_emp_record() throws InterruptedException
	{
		datepicker.datepicker_landing_page();
		
		datepicker.addempbutton();
		datepicker.enter_company_name("Google");
		Thread.sleep(4000);
		datepicker.start_date("01-01-2022");
		Thread.sleep(4000);
		datepicker.end_date("01-01-2023");
		Thread.sleep(4000);
		datepicker.add_button();
		Thread.sleep(4000);
		datepicker.company_name_check("Google");
	}
	public void usecase_overlap() throws InterruptedException
	{
	    datepicker.datepicker_landing_page();
		datepicker.addempbutton();
		datepicker.enter_company_name("Google");
		Thread.sleep(4000);
		datepicker.start_date("01-01-2022");
		Thread.sleep(4000);
		datepicker.end_date("01-01-2023");
		Thread.sleep(4000);
		datepicker.add_button();
	}
	public void usecase_non_overlap() throws InterruptedException
	{
	    datepicker.datepicker_landing_page();
		datepicker.addempbutton();
		datepicker.enter_company_name("tcs");
		Thread.sleep(4000);
		datepicker.start_date("01-01-2024");
		Thread.sleep(4000);
		datepicker.end_date("01-01-2025");
		Thread.sleep(4000);
		datepicker.add_button();
		datepicker.company_name_check("tcs");
	}
	public void usecase_invalid() throws InterruptedException
	{
	    datepicker.datepicker_landing_page();
		datepicker.addempbutton();
		datepicker.enter_company_name("tcs");
		Thread.sleep(4000);
		datepicker.start_date("01-01-2024");
		Thread.sleep(4000);
		datepicker.end_date("01-01-2025");
		a.sendKeys(Keys.ESCAPE).perform();
		//Thread.sleep(4000);
		//datepicker.add_button();
		//datepicker.nonoverlap_company_name_check();
	}
	@Test 
	public void overlapping_emp_dates() throws InterruptedException
	{
		valid_emp_record();
		Thread.sleep(4000);
		usecase_overlap();
		datepicker.check_overlap();	
	}
	@Test
	public void non_overlapping_emp_enroll() throws InterruptedException
	{
		valid_emp_record();
		Thread.sleep(4000);
		usecase_non_overlap();
		
	}
	@Test
	public void invalid_scenario() throws InterruptedException
	{
		non_overlapping_emp_enroll();
		int pc=datepicker.added_content_count();
		
		usecase_invalid();
		int ac=datepicker.added_content_count();
		Assert.assertTrue(pc==ac);
		
	}
}
