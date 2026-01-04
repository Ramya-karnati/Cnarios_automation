package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Pages.Button;

public class Buttontest {
	
	WebDriver driver;
	Button buttonpage;
	

	@BeforeClass
	public void start()
	{
		driver= new ChromeDriver();
		buttonpage= new Button(driver);
	}
	 @Test
	   public void BTN_001() throws InterruptedException
	   {
		   buttonpage.goto_button_page();
		   buttonpage.click_follow();
		   buttonpage.checck_following();
	   }

}
