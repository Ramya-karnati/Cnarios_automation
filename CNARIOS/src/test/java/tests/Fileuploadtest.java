package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Pages.Fileupload;

public class Fileuploadtest {
	WebDriver driver;
	Fileupload fileupload;
	@BeforeClass
	public void start()
	{
		driver= new ChromeDriver();
		fileupload= new Fileupload(driver);
		
				
	}
	
	@Test
	public void Upload_and_preview_valid_TXT_file() throws InterruptedException
	{
		fileupload.Fileupload_landingpage();
		fileupload.txtfile_upload();
		fileupload.preview_text();
	}
     @Test
     public void Reject_unsupported_file_types()
     {
    	 fileupload.Fileupload_landingpage();
    	 fileupload.invalid_img();
     }
     
     @Test
     public void Show_message_for_empty_TXT_file()
     {
    	 fileupload.Fileupload_landingpage();
    	 fileupload.empty_filr();
    	 
     }
}
