package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Pages.Link;

public class Linktest {
WebDriver driver;
Link link;
	
	@BeforeClass
	public void start()
	{
		driver = new ChromeDriver();
		link= new Link(driver);
		link.link_landing_page();
		  
		
	}
   @Test
   public void Verify_inpage_navigation_link_works_correctly() 
   {
	   link.in_page_navigationlink();
	 
   }
   @Test
   public void External_link_opens_in_new_tab() throws InterruptedException {
	   
	   link.externalnavigationlink();
	   
   }
   @Test
   public void External_link_opens_in_new_window() throws InterruptedException {
	   
	   link.externalnavigationwindowlink();
	   
   }
   @Test
   public void  Clicking_broke_link_leadsto_error_page() {
	   
	   
	   link.brokenlink();
   }
   @Test
   public void  YouTube_link_opens_in_a_tab() {
	   
	   link.followus_on_youtube();
	   
   }
   
  
}
