package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Pages.Form;

public class Formtest {
	WebDriver driver;
	Form form;
	
	@BeforeClass
	public void start()
	{
		driver = new ChromeDriver();
		form = new Form(driver);
	}

	
	@Test
	public void Submit_form_with_valid_data() throws InterruptedException
	{
		form.form_landing_page();
		form.details("ramya", "test@gmail.com", "8317502822");
	}
	@Test
	public void Submit_form_with_missing_required_fields() throws InterruptedException
	{
		form.form_landing_page();
		form.details_missed_some("ramya");
		
	}
	@Test
	public void Invalid_email_format_validation() throws InterruptedException
	{
		form.form_landing_page();
		form.emial_missed_error("ramya", "rtyuio6789", "34567890");
		
	}
	@Test
	public void Phone_number_with_less_than_7_digits() throws InterruptedException
	{
		form.form_landing_page();
		form.phone_nmber_missed_error("ramya", "test@gmail.com", "123456");
		
	}

	@Test
	public void Tickets_less_than_1() throws InterruptedException
	{
		form.form_landing_page();
		form.ticket_missed_error("ramya", "test@gmail.com", "8317502822");
		
	}

	
	
	
}
