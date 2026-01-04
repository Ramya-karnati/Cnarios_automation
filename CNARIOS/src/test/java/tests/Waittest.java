package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Pages.Wait;

public class Waittest {
	WebDriver driver;
	Wait wait;
	
	@BeforeClass
	public void start()
	{
		driver= new ChromeDriver();
		wait= new Wait(driver);
				
			
				
	}
	
	@Test
	public void Add_item_to_cart_and_verify_toast_message()
	{
		wait.Wait_landingpage();
		wait.adto_cart();
		wait.itemsuccessfully_added_toast_mesg();
		wait.toast_close();
		
		
	}
	
	@Test
	public void Toast_auto_dismisses_after_timeout()
	{
		wait.Wait_landingpage();
		wait.adto_cart();
		wait.itemsuccessfully_added_toast_mesg();
	
		
	}
	
	
	

}
