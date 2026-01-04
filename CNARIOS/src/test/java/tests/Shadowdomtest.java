package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.annotations.TestInstance;

import Pages.Shadowdom;

public class Shadowdomtest {
	
	WebDriver driver;
	Shadowdom shadowdom;
	
	@BeforeClass
	public void start()
	{
		driver = new ChromeDriver();
		shadowdom= new Shadowdom(driver);
	}

	@Test
	public void Enter_username_and_password_and_click_login()
	{
		shadowdom.shadowdom_landingpage();
		shadowdom.finding_host("ramya", "wasteruncle");
	}
	@Test
	public void Click_login_with_empty_inputs()
	{
		shadowdom.shadowdom_landingpage();
		shadowdom.finding_host("", "");
	}
	@Test
     public void External_fill_button_populates_Shadow_DOM_inputs()
	{
		shadowdom.shadowdom_landingpage();
		shadowdom.fill_form();
	}
	@Test
    public void External_reset_button_clears_Shadow_DOM_inputs()
	{
		shadowdom.shadowdom_landingpage();
		shadowdom.reset_fill_form();
	}
	
	
}
