package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Pages.Keyboard;

public class Keyboardtest {

	WebDriver driver;
	Keyboard keyboard;
	Actions a;
	@BeforeClass
	public void start()
	{
		driver= new ChromeDriver();
		keyboard= new Keyboard(driver);
		a= new Actions(driver);
	}
	
	@Test
	public void Send_a_normal_text_message()
	{
		keyboard.keyboard_landingpage();
		keyboard.enter_text("Hi Hello");
		keyboard.click_send();
		keyboard.chatarea("Hi Hello");
	}
	@Test
	public void Send_message_with_clickable_link()
	{
		keyboard.keyboard_landingpage();
		keyboard.enter_text("https://www.google.com");
		keyboard.click_send();
		keyboard.chatarea("https://www.google.com");
		keyboard.link_click("google");
	}
	@Test
	public void Ctrl_Click_to_preview_link_before_sending()
	{
		keyboard.keyboard_landingpage();
		keyboard.enter_text("https://www.google.co");
		keyboard.control_lick_clcik("google");
		
	}
	@Test
	
	public void Click_link_without_Ctrl_in_preview()
	{
		keyboard.keyboard_landingpage();
		keyboard.enter_text("https://www.google.co");
		keyboard.without_control_lick_clcik("google");
	}
	@Test
	public void Send_message_using_Enter_key()
	{
		keyboard.keyboard_landingpage();
		keyboard.enter_text("hi");
		keyboard.sned_test_using_enterjey();
		keyboard.chatarea("hi");
	}
	
}
