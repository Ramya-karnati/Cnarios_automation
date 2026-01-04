package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Pages.Exitintent;

public class Exitintenttest {
      WebDriver driver;
      Exitintent exitintent;
      
      @BeforeClass
      public void start()
      {
    	  driver= new ChromeDriver();
    	  exitintent= new Exitintent(driver);  
      }
      
      @Test
      public void Exit_intent_popup_appears_when_user_moves_cursor_to_top()
      {
    	  exitintent.exitintent_landing_page();
    	  exitintent.wait_move_cursor();
      }
      @Test
      public void Submit_feedback_through_exit_intent_popup() throws InterruptedException
      {
    	  exitintent.exitintent_landing_page();
    	  exitintent.wait_move_cursor();
    	  exitintent.feebeack();
      }
      @Test
      public void Dismiss_exit_intent_popup_using_close_button()
      {
    	  exitintent.exitintent_landing_page();
    	  exitintent.wait_move_cursor();
    	  exitintent.close_modal();
    	  
      }
      @Test
      public void   Exit_intent_popup_appear_only_once_per_session() throws InterruptedException
      {
    	  exitintent.exitintent_landing_page();
    	  exitintent.wait_move_cursor();
    	  exitintent.refresh();
    	  
    	  
      }
    
      
      
}
