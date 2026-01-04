package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Pages.Multiwindow;

public class Multiwindowtest {

	WebDriver driver;
	Multiwindow mul;
	@BeforeClass
	public void start()
	{
		driver= new ChromeDriver();
		mul= new Multiwindow(driver);
	}
	
	@Test
	public void Open_link_in_new_tab()
	{
		mul.multiwindow_landingpage();
		mul.click_learn_about_link();
	}
	
	@Test
	public void Open_link_in_new_window()
	{
		mul.multiwindow_landingpage();
		mul.click_tiime_picker_link();
		
	}
	@Test
	public void Broken_or_missing_navigation()
	{
		driver.navigate().to("https://www.cnarios.com/concept/xyz");
		driver.manage().window().maximize();
		Assert.assertTrue(driver.findElement(By.xpath("//h1[text()='404']")).isDisplayed());
	}
	
	
}
