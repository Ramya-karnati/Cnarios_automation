package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Form {
	
	WebDriver driver;
	
	public Form(WebDriver dr)
	{
		driver = dr;
		PageFactory.initElements(driver, this);
	}
	@FindBy(how=How.XPATH,using="(//input[@type='text'])[1]")
	WebElement user_name;
	@FindBy(how=How.XPATH,using="(//input[@type='text'])[2]")
	WebElement mail_;
	@FindBy(how=How.XPATH,using="(//input[@type='text'])[3]")
	WebElement phonenumber_;
	@FindBy(how=How.XPATH,using="//div[@aria-label='Select Event']")
	WebElement event ;
	@FindBy(how=How.XPATH,using="//li[text()='Automation Summit']")
	WebElement selecting_event;
	@FindBy(how=How.XPATH,using="//input[@type='number']")
	WebElement number;
	@FindBy(how=How.XPATH,using="//button[@type='submit']")
	WebElement submit;
	@FindBy(how=How.XPATH,using="//button[text()='Close']")
	WebElement close_modal;
	@FindBy(how=How.XPATH,using="//button[text()='Confirm']")
	WebElement confirm_modal;
	@FindBy(how=How.XPATH,using="//h2[text()='Confirm Registration']")
	WebElement modal_dialouge;
	@FindBy(how=How.XPATH,using="//p[text()='Enter a valid email address']")
	WebElement email_eroor;
	@FindBy(how=How.XPATH,using="//p[text()='Enter a valid phone (7-15 digits)']")
	WebElement phone_eroor;
	@FindBy(how=How.XPATH,using="//p[text()='Enter an integer between 1 and 10']")
	WebElement ticket_eroor;
	
	
	public void form_landing_page()
	{
		driver.navigate().to("https://www.cnarios.com/concepts/form#try-it-yourself");
		driver.manage().window().maximize();
	}
	public void details(String username,String mail, String phonenumber) throws InterruptedException
	{
		user_name.sendKeys(username);
		mail_.sendKeys(mail);
		phonenumber_.sendKeys(phonenumber);
		event.click();
		selecting_event.click();
		number.sendKeys("");
		submit.click();
		Thread.sleep(5000);
			WebElement name =driver.findElement(By.xpath("//strong[text()='Full name:']/following-sibling::span"));
			String name_text=name.getText();
			System.out.print(name_text);
			WebElement email =driver.findElement(By.xpath("//strong[text()='Email:']/following-sibling::span"));
			String email_text=email.getText();
			WebElement phone_number =driver.findElement(By.xpath("//strong[text()='Phone:']/following-sibling::span"));
			String phone_text=phone_number.getText();
			WebElement event_text= driver.findElement(By.xpath("//span[@data-testid='confirm-event']"));
			String storing_event_text=event_text.getText();
			WebElement tickets= driver.findElement(By.xpath("//strong[text()='Tickets:']"));
			String ticket_numbers=event_text.getText();
			WebElement event_id= driver.findElement(By.xpath("//li[@data-testid='ticket-id-item']"));
			String id=event_id.getText();
			
					
			
		Assert.assertTrue( modal_dialouge.isDisplayed());
		System.out.print("------------------------------------------------------------------------------------------------------");
		System.out.print(username);
		System.out.print("------------------------------------------------------------------------------------------------------");
		Assert.assertTrue(name_text.contains(username));
		
		Assert.assertTrue(email_text.contains(mail));
		Assert.assertTrue(phone_text.contains(phonenumber));
		Assert.assertTrue(storing_event_text.contains("Automation Summit"));
		Assert.assertTrue(ticket_numbers.contains("1"));
		Assert.assertTrue(close_modal.isDisplayed());
		Assert.assertTrue(confirm_modal.isDisplayed());
		Assert.assertTrue(id.contains("EVT102"));
		
	}

	public void details_missed_some(String username) throws InterruptedException
	{
				user_name.sendKeys(username);
		//mail_.sendKeys(mail);
		//phonenumber_.sendKeys(phonenumber);
		event.click();
		selecting_event.click();
		number.sendKeys("");

		Assert.assertTrue(submit.isEnabled()==false);		
		
		
	}
	public void emial_missed_error(String username,String mail, String phonenumber) throws InterruptedException 
	{
		user_name.sendKeys(username);
		mail_.sendKeys(mail);
		phonenumber_.sendKeys(phonenumber);
		event.click();
		selecting_event.click();
		number.sendKeys("");
		Thread.sleep(5000);
		//submit.click();	
		Assert.assertTrue(email_eroor.isDisplayed());
		
		
	}
	public void phone_nmber_missed_error(String username,String mail, String phonenumber) throws InterruptedException 
	{
		user_name.sendKeys(username);
		mail_.sendKeys(mail);
		phonenumber_.sendKeys(phonenumber);
		event.click();
		selecting_event.click();
		number.sendKeys("");
		Thread.sleep(5000);
		//submit.click();	
		Assert.assertTrue(phone_eroor.isDisplayed());
		
		
	}
	public void ticket_missed_error(String username,String mail, String phonenumber) throws InterruptedException 
	{
		user_name.sendKeys(username);
		mail_.sendKeys(mail);
		phonenumber_.sendKeys(phonenumber);
		event.click();
		selecting_event.click();
		number.sendKeys("0");
		Thread.sleep(5000);
		//submit.click();	
		Assert.assertTrue(ticket_eroor.isDisplayed());
		
		
	}
}
