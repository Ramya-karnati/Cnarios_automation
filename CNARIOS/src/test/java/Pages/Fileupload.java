package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Fileupload {
	WebDriver driver;
	
	public Fileupload(WebDriver dr)
	{
		driver= dr;
		PageFactory.initElements(dr, this);
	}
	@FindBy(how=How.XPATH,using="//input[@type='file']")
	WebElement upload_area;
	@FindBy(how=How.XPATH,using="//p[text()='Only .txt files are allowed.']")
	WebElement invailderror;
	@FindBy(how=How.XPATH,using="//p[text()='File is empty.']")
	WebElement emptyerror;
	
	
	
	public void Fileupload_landingpage()
	{
		driver.navigate().to("https://www.cnarios.com/concepts/fileupload#try-it-yourself");
		driver.manage().window().maximize();
	}
	public void txtfile_upload()
	{
		upload_area.sendKeys("C:\\Users\\Dell\\Downloads\\IMP CODE.txt");
	}
	
	
	public void preview_text() throws InterruptedException
	{
		WebElement preview_contetnt=driver.findElement(By.xpath("//div[contains(@class,'bg-gray-100')]/p"));
		
		String text=preview_contetnt.getText();
		
		System.out.println(text);
		Thread.sleep(10000);
		
		Assert.assertTrue(text.contains("TRY"));
	}
	public void invalid_img() {
		
		upload_area.sendKeys("C:\\Users\\Dell\\Downloads\\Suresh & Babitha (1).png");
		Assert.assertTrue(invailderror.isDisplayed());
		
		
	}
	
public void empty_filr() {
		
		upload_area.sendKeys("C:\\Users\\Dell\\ram.txt");
		Assert.assertTrue(emptyerror.isDisplayed());
		
		
	}
	
	
	
	

}
