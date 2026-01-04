package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Pages.Role_Based_Login_Flow;

public class Role_Based_Login_Flow_test {

	
	WebDriver driver;
	Role_Based_Login_Flow Role;
	@BeforeClass
	public void start()
	{
		driver= new ChromeDriver();
		Role = new Role_Based_Login_Flow(driver);
	}
	@Test
	public void Empty_fields_validation()
	{
		Role.landing_page();
		Role.empty_fileds_error();
	}
	@Test
	public void Login_as_user()
	{
		Role.landing_page();
		Role.successful_user_details("user", "user123");		
		
	}
	@Test
	public void Logout_functionality()
	{
		Role.landing_page();
		Login_as_user();
		Role.logout();
	     
	}
}
