package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Datepicker {
	
	WebDriver driver;
	
	public Datepicker(WebDriver dr)
	{
		driver= dr;
		PageFactory.initElements(dr, this);
	}
	
	@FindBy(how=How.XPATH,using ="//button[text()='Add Employment']")
	WebElement addempbt;
	@FindBy(how=How.XPATH,using="//button[text()='Add']")
	WebElement addbt;
	@FindBy(how=How.XPATH,using="//*[text()='Google']")
	WebElement company_check;
	@FindBy(how=How.XPATH,using="//*[text()='tcs']")
	WebElement non_overlap_company_check;
	@FindBy(how=How.XPATH,using="(//div[contains(@class,'MuiAlert-message')])[2]")
	WebElement overlap_check;
	
	public void datepicker_landing_page()
	{
		driver.navigate().to("https://www.cnarios.com/concepts/datepicker#try-it-yourself");
		driver.manage().window().maximize();
	
	}
	public void addempbutton()
	{
		addempbt.click();
	}
	public void enter_company_name(String company_name)
	{
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys(company_name);
	}
	public void start_date(String start_date)
	{
		driver.findElement(By.xpath("(//input[@type='date'])[1]")).sendKeys(start_date);
	}
	public void end_date(String end_date)
	{
		driver.findElement(By.xpath("(//input[@type='date'])[2]")).sendKeys(end_date);
	}
	public void add_button()
	{
		addbt.click();
	}
	public void company_name_check(	String company)
	{
		WebElement ccheck=driver.findElement(By.xpath("//*[text()='"+company+"']"));
		Assert.assertTrue(ccheck.isDisplayed());
		
	}
	public void check_overlap()
	{
		Assert.assertTrue(overlap_check.isDisplayed());
	}
	
	public int added_content_count()
	{
		int count=driver.findElements(By.xpath("//h6[text()='Employment History']/following-sibling::div/div")).size();
		return count;
	}

}
