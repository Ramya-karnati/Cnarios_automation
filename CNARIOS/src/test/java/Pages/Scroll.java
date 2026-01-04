package Pages;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Scroll {
	WebDriver driver;
	
	public Scroll(WebDriver dr) {
		
		driver =dr;
		PageFactory.initElements(dr, this);
	}
      
	@FindBy(how=How.XPATH,using="(//div[contains(@class,'MuiCardContent-root')])[2]")
	WebElement courseclick;
	public void scroll_landingpage() {
		
		driver.navigate().to("https://www.cnarios.com/concepts/scroll#try-it-yourself");
		driver.manage().window().maximize();
		
		
	}
	
	public void course() {
		
		
		int courses = driver.findElements(By.xpath("//div[contains(@class,'MuiCardContent-root')]")).size();
		System.out.print(courses);
		Assert.assertTrue(courses==8);

	}
	public void click_on_course()
	{
		courseclick.click();
		WebElement course_heading=driver.findElement(By.xpath("(//div[contains(@class,'p-4')])[2]/h5"));
		WebElement course_discription=driver.findElement(By.xpath("(//div[contains(@class,'p-4')])[2]/p"));
		Assert.assertTrue(course_heading.isDisplayed());
		Assert.assertTrue(course_discription.isDisplayed());
			
}
}
