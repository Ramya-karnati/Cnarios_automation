package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Pages.Slider;

public class Slidertest {
	WebDriver driver;
    Slider slider;	
	@BeforeClass
	public void start()
	{
		driver = new ChromeDriver();
		slider = new Slider(driver);
		
		
	}
	
	@Test
	public void Submit_a_valid_rating_using_the_slider()
	{
		slider.slider_landingpage();
		slider.slider_move(400);
		slider.submit();
		slider.rating_check();
	}
	@Test
	public void  Prevent_rating_submission_without_slider_interaction()	
	{
		slider.slider_landingpage();
		slider.submit();
		slider.rating_check();
		slider.without_silder_move_error_check();
		
	}
	@Test
	public void Display_userreview_below_slider_after_submission() throws InterruptedException {
		
		slider.slider_landingpage();
		slider.slider_move(500);
		
		slider.textarea("super");		
		
	}
	@Test
	public void Prevent_duplicate_submissions() 
	{
		slider.slider_landingpage();
		slider.slider_move(500);
		slider.submit();
		slider.disable_check(500);
		
	}
	
	

}
