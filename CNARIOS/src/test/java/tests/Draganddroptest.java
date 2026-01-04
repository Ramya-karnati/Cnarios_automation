package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Pages.Draganddrop;

public class Draganddroptest {
       WebDriver driver;
       Draganddrop dd;
       @BeforeClass
       public void start()
       {
    	   driver= new ChromeDriver();
    	   dd= new Draganddrop(driver);
       }
       
       @Test
       public void Drag_a_task_from_NotStarted_to_In_Progress()
       {
    	   dd.DD_landing_page();
    	   dd.check_status("Design layout", "Not Started");
    	   dd.Drag_from_onestate_otherstate("Design layout", 2);
    	   dd.check_status("Design layout", "In Progress");
       }
       @Test
        public void Attempt_to_drop_card_outside_column()
        {
        	dd.DD_landing_page();
     	   dd.check_status("Design layout", "Not Started");
     	  dd.Drag_from_onestate_outside("Design layout", 1);
    	   dd.check_status("Design layout", "Not Started");

        }
}
