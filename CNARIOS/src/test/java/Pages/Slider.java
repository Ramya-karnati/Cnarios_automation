package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Slider {

	WebDriver driver;
	
	Actions action;
	
	public Slider(WebDriver dr)
	{
		driver =dr;
		
		action = new Actions(driver);
		PageFactory.initElements(driver, this);
	}
	@FindBy(how=How.XPATH,using="//button[text()='Submit Rating']")
	WebElement submit;
	@FindBy(how=How.XPATH,using="//p[text()='Current Average Rating: ']]")
	WebElement avg_check;
	@FindBy(how=How.XPATH,using="//div[text()='Please provide a rating using the slider.']")
	WebElement error;
	@FindBy(how=How.XPATH,using="//textarea[@id='«r1»']")
	WebElement textarea;
	
	
	
	
	
	
	public void slider_landingpage()
	{
		driver.navigate().to("https://www.cnarios.com/concepts/slider#try-it-yourself");
		driver.manage().window().maximize();
		
	}
	public void slider_move(int value) {
		WebElement dragpoint= driver.findElement(By.xpath("//span[contains(@class,'MuiSlider-thumb')]"));
		action.dragAndDropBy(dragpoint, (int) value, 0).build().perform();
	}
	
	public void submit() 
	{
		submit.click();
		
	}
	
	public void rating_check() {
		
		WebElement rating=driver.findElement(By.xpath("(//p[contains(@class,'MuiTypography-root')])[3]"));
		String rating_text=rating.getText();
		
		//Assert.assertTrue(avg_check.isDisplayed());
		Assert.assertTrue(rating_text.contains("8.2"));
		Assert.assertTrue(rating_text.contains("Current Average Rating: "));
	}
	public void without_silder_move_error_check() {
		
		Assert.assertTrue(error.isDisplayed());
	}
	public void textarea(String text)
	{
		textarea.sendKeys(text);
		
		submit.click();
	
		String text_check=driver.findElement(By.xpath("//div[contains(@class,'mt-6')]/p")).getText();
		//String text_check=driver.findElement(By.xpath("//p[text()="+text+"]")).getText();
		
		System.out.print(text_check);
		Assert.assertTrue(text_check.contains("super"));
	}
	public void disable_check(int value) {
		
			WebElement dragpoint= driver.findElement(By.xpath("//span[contains(@class,'MuiSlider-thumb')]"));
			action.dragAndDropBy(dragpoint, (int) value, 0).build().perform();

		Assert.assertTrue(dragpoint.isEnabled());
		
	}
	
		
}
	
	

