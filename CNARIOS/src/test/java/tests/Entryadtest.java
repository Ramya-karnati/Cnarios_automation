package tests;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Pages.Entryad;

public class Entryadtest {
	WebDriver driver;
	Entryad entryad;
	@BeforeClass
	public void start()
	{
		driver= new ChromeDriver();
		entryad= new Entryad(driver);
	}
	
	@Test
	
	public void Verify_EntryAd_popup_appears_on_first_page_visit() throws InterruptedException
	{
		entryad.Enrtyad_landing_page();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		entryad.Entryad_popup_title();
		
	}
	@Test
	public void Verify_closing_the_EntryAd_popup_with_Dont_show_again_today_checked() throws InterruptedException
	{
		entryad.Enrtyad_landing_page();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		entryad.close_click();
	}
	@Test
	public void Verify_clicking_Start_Free_Trial_button_triggers_correct_action() throws InterruptedException
	{
		entryad.Enrtyad_landing_page();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	entryad.freetrail();
		
	}
	@Test
	public void Verify_EntryAd_popup_does_not_reappear_after_closing_within_same_session() throws InterruptedException
	{
		entryad.Enrtyad_landing_page();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		entryad.close_click();
		driver.navigate().refresh();
		entryad.newwindow_notshowing_popip();
	
		
	}
	

}
