package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Iframe {
	
	WebDriver driver;
	
	public Iframe(WebDriver dr)
	{
		driver=dr;
		PageFactory.initElements(driver,this);
	}
	
   @FindBy(how=How.XPATH,using="//iframe[@title='Payment Form']")
	WebElement ifra;
 
 
	@FindBy(how=How.ID,using="pay-btn")
	WebElement paynow;
	@FindBy(how=How.ID,using="cardNumberError")
	WebElement cardnumber_error;
	@FindBy(how=How.ID,using="expiryError")
	WebElement expairtdate_error;
	@FindBy(how=How.ID,using="cvvError")
	WebElement cvv_error;
	@FindBy(how=How.XPATH,using="//h2[text()='Payment Successful']")
	WebElement pay_successful;
	@FindBy(how=How.XPATH,using="//p[text()='Card Number: ']")
	WebElement vcard;
	@FindBy(how=How.XPATH,using="//p[text()='Expiry Date: ']")
	WebElement vex;
	@FindBy(how=How.XPATH,using="//p[text()='CVV: ']")
	WebElement cvvv;
	@FindBy(how=How.XPATH,using="//button[text()='Close']")
	WebElement close;
	
	
	
	public void iframe_landingpage()
	{
		driver.navigate().to("https://www.cnarios.com/concepts/iframe#try-it-yourself");
		driver.manage().window().maximize();
	}
	public void switc_iframe()
	{
		driver.switchTo().frame(ifra);
		
	}
	public void click_paynow()
	{
		
		paynow.click();
			
	}
	public void errors_check()
	{
		Assert.assertTrue(cardnumber_error.isDisplayed());
		Assert.assertTrue(expairtdate_error.isDisplayed());
		Assert.assertTrue(cvv_error.isDisplayed());
	}
	public void cardnumber_error()
	{
		Assert.assertTrue(cardnumber_error.isDisplayed());
	}
	public void details(String cardnumber,String expairy, String cvv)
	{
		driver.findElement(By.id("cardNumber")).sendKeys(cardnumber);
		driver.findElement(By.id("expiry")).sendKeys(expairy);
		driver.findElement(By.id("cvv")).sendKeys(cvv);	
	}
	
	public void default_window()
	{
		driver.switchTo().defaultContent();
	}
	public void moadl_window_check(String cnum,String cexp,String ccvv)
	{
		
		Assert.assertTrue(pay_successful.isDisplayed());
		String carddetailsv=vcard.getText();
		System.out.println(carddetailsv);
		Assert.assertTrue(carddetailsv.contains(cnum));
		String expiartdeatilsv=vex.getText();
		Assert.assertTrue(expiartdeatilsv.contains(cexp));
		String cvvdetailsv=cvvv.getText();
		Assert.assertTrue(cvvdetailsv.contains(ccvv));
		close.click();	
		Assert.assertTrue(driver.findElement(By.xpath("//h5[text()='Checkout Page']")).isDisplayed());
		
	}
	
}
