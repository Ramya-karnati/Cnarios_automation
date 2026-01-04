package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Pages.Dropdown;

public class Dropdowntest {
	
	WebDriver driver;
	Dropdown dropdown;	
	
	@BeforeClass
	public void start()
	{
		driver= new ChromeDriver();
			dropdown= new Dropdown(driver);
	}
	@Test
	
	public void select_valid_country()
	{
		dropdown.dropdwon_landing_page();
		dropdown.dropdwonbutton();
		dropdown.select_country_name("India");
		dropdown.currency_check("INR");
	}
	
@Test
	
	public void clear_selected_country()
	{
		dropdown.dropdwon_landing_page();
		dropdown.dropdwonbutton();
		dropdown.select_country_name("India");
		dropdown.clear_results();
		dropdown.currency_check("---");
	}
@Test	
  public void search_country_from_dropdown()
  {
	dropdown.dropdwon_landing_page();
	  dropdown.search_text("Can");
	  
	  
  }
@Test
public void select_country_whichisnotin_list()
{
	dropdown.dropdwon_landing_page();
	dropdown.invalid_search_text("wakana");
}

@Test
public void just_check()
{
	dropdown.dropdwon_landing_page();
	dropdown.notext_on_serach();
	dropdown.currency_check("---");
}
 

}
