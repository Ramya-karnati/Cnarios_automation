package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Keyboard {

	
	WebDriver driver;
	Actions a;
	
	public Keyboard(WebDriver dr)
	{
		driver= dr;
		PageFactory.initElements(driver, this);
		a=new Actions(driver);
	}
	
	@FindBy(how=How.XPATH,using="//textarea[@placeholder='Type a message...']")
	WebElement textarea;
	@FindBy(how=How.XPATH,using="//button[text()='Send']")
	WebElement send;
	
	
	
	public void keyboard_landingpage()
	{
		driver.navigate().to("https://www.cnarios.com/concepts/keyboard#try-it-yourself");
		driver.manage().window().maximize();
	}
	
	public void enter_text(String text)
	{
		textarea.sendKeys(text);
	}
	public void click_send()
	{
		send.click();
	}
	public void chatarea(String text)
	{
		
		String text_check=driver.findElement(By.xpath("//button[text()='Send']/parent::div/preceding-sibling::div/p")).getText();
		System.out.println(text_check);
		Assert.assertTrue(text_check.equals(text));
	}
	public void link_click(String tex)
	{
		int prewindow=driver.getWindowHandles().size();
		System.out.print(prewindow);
		driver.findElement(By.xpath("//a[text()='https://www."+tex+".com']")).click();
		 int postwindow=driver.getWindowHandles().size();
		System.out.print(postwindow);
		Assert.assertTrue(prewindow+1==postwindow);
	}
	public void control_lick_clcik(String tex)
	{
		int prewindow=driver.getWindowHandles().size();
		System.out.print(prewindow);
		WebElement ele=driver.findElement(By.xpath("//a[text()='https://www."+tex+".co']"));
		a.keyDown(Keys.CONTROL).click(ele).perform();
		int postwindow=driver.getWindowHandles().size();
		System.out.print(postwindow);
		Assert.assertTrue(prewindow+1==postwindow);
	}
	public void without_control_lick_clcik(String tex)
	{
		int prewindow=driver.getWindowHandles().size();
		System.out.print(prewindow);
		WebElement ele=driver.findElement(By.xpath("//a[text()='https://www."+tex+".co']"));
		a.click(ele).perform();
		int postwindow=driver.getWindowHandles().size();
		System.out.print(postwindow);
		Assert.assertTrue(prewindow==postwindow);
	}
	
	public void sned_test_using_enterjey()
	{
		textarea.sendKeys(Keys.ENTER);
	}
}
