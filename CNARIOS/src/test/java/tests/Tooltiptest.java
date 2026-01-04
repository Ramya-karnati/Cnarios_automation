package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Pages.Tooltip;

@Test
public class Tooltiptest {
	WebDriver driver;
	Tooltip tooltip;
	@BeforeClass
	public void start()
	{
		driver = new ChromeDriver();
		tooltip= new Tooltip(driver);
				
	}
	@Test
	public void Render_newsletter_subscription_form_with_tooltips()
	{
		tooltip.tooltip_landingpage();
		tooltip.hover_point(3);
		tooltip.email_hover_text_verification();
		tooltip.hover_point(4);
		tooltip.Topic_hover_text_verification();
		
	}
	@Test
	public void Validate_required_fields_with_tooltip_guidance()
      {
    	  tooltip.tooltip_landingpage();
    	   tooltip.details_enter("","");
    	  tooltip.subscribe_disable();
      }
	
	@Test
	public void Successful_form_submission_with_tooltips()
    {
  	  tooltip.tooltip_landingpage();
  	  tooltip.email_details_enter("test@gamil.com");
  	  tooltip.Topic_details_enter("Sports");
  	  tooltip.subscribe();
    }
	@Test
	public void Invalid_email_format_validation()
	{
		tooltip.tooltip_landingpage();
	  	  tooltip.email_details_enter("test@gamil.com");
	  	  tooltip.Topic_details_enter("Sports");
	  	  tooltip.subscribe();
	}
}
