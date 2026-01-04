package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Pages.Timepicker;

public class Timepickertest {
	WebDriver driver;
	Timepicker timepicker;
    @BeforeClass
	public void start()
	{
		driver = new ChromeDriver();
		timepicker= new Timepicker(driver);
	}
	
	@Test
	public void Appointment_witin_workinghours()
	{
		timepicker.timepicker_landingpage();
		timepicker.select_time("10:00");
		timepicker.successful_check("10:00");
	}
	@Test
	public void Appointment_before_workinghours()
	{
		timepicker.timepicker_landingpage();
		timepicker.select_time("08:45");
		timepicker.beforeopening_check("08:45");
	}
}
