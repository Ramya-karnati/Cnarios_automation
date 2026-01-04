package tests;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Pages.Scroll;

public class Scrolltest {

	WebDriver driver;
	Scroll scroll;
	
	@BeforeClass
	public void start() {
		
		driver= new ChromeDriver() ;
		scroll= new Scroll(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
	}
	@Test
	public void Initial_load_displays_first_courses()
	{
		scroll.scroll_landingpage();
		
		scroll.course();
	}
	@Test
	public void Click_on_course_card_preview()
	
	{
		scroll.scroll_landingpage();
		scroll.click_on_course();
	}
}
