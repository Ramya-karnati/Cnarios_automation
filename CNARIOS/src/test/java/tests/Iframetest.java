package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Pages.Iframe;

public class Iframetest {
	WebDriver driver;
	Iframe ifr;
	@BeforeClass
	public void start()
	{
		driver= new ChromeDriver();
		ifr= new Iframe(driver);
				
	}
	
	@Test
	public void Show_validation_empty_fields()
	{
		ifr.iframe_landingpage();
		ifr.click_paynow();
		ifr.errors_check();
	}
	@Test
	public void Validate_card_number_format()
	{
		ifr.iframe_landingpage();
		ifr.switc_iframe();
		ifr.details("1234","02/26","170");
		ifr.click_paynow();
		ifr.cardnumber_error();
	}
	
	@Test
	public void Successful_payment_data_submission()
	{
		ifr.iframe_landingpage();
		ifr.switc_iframe();
		ifr.details("4242424242424242","02/26","170");
		ifr.click_paynow();
		ifr.default_window();
		ifr.moadl_window_check("4242424242424242","02/26","170");
		
	}

}
