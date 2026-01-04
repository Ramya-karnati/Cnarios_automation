package tests;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Pages.Modal;

public class Modaltest {
	WebDriver  driver;
	Modal modal;
	Actions a;
	@BeforeClass
	public void start()
	{
		driver = new ChromeDriver();
		modal= new Modal(driver);
	
	}
         @Test
         public void Modal_should_appear_with_confirmation_message()
         {
        	 modal.modal_landing_page();
        	 modal.click_delete_button();
        	 modal.modal_verf();
        	 modal.modal_cancel();
         }
         
         @Test
         public void Confirm_delete_action_from_modal()
         {
        	 modal.modal_landing_page();
        	 modal.click_delete_button();
        	 modal.modal_verf();
        	 modal.modal_delete();
         }
         
         @Test
         public void Press_Escape_key_to_close_modal()
         {
        	 modal.modal_landing_page();
        	 modal.click_delete_button();
        	 modal.modal_verf();
        	 modal.esc();
         }
        	 
}

