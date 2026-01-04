package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v136.network.model.ReportStatus;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
//import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import Pages.Alert;

public class Alertstest {
        WebDriver driver;
        Alert alert;
        ExtentReports extent = new ExtentReports();
        @BeforeClass
        public void start()
        {
        	
        	ExtentSparkReporter spark= new ExtentSparkReporter("C:\\Users\\Dell\\eclipse-workspace\\CNARIOS\\src\\test\\java\\Result\\index.html");
        	extent.attachReporter(spark);        			
      
        	driver= new ChromeDriver();
        	alert= new Alert(driver);
        }
        public void testcase_pass(String title, String description)
        {
      
			ExtentTest test =extent.createTest(title);
			test.pass(description);
			
        }
        public void testcase_fail(String title, String description)
        {

			ExtentTest test =extent.createTest(title);
			test.fail(description);
        }
        @AfterMethod
        public void end()
        {
        	extent.flush();
        }
        @Test
        public void Alert_acccept_confirmation()
        {
            try {
        	alert.alert_landingpage();
        	alert.delete();
        	alert.accept_alert();
        	testcase_pass("Alert_acccept_confirmation","passed this case");
            }
            catch(Exception e)
            {
            	testcase_fail("Alert_acccept_confirmation",e.getMessage());
            }
        	
        	
        	
        }
        @Test
        public void first()
        {
        	try {
        	alert.alert_landingpage();
        	alert.delete();
        
        	}
        	catch(Exception e )
        	{
        		Assert.assertTrue(false);
        	}
        	
        }
        @Test
        public void Alert_dismiss_confirmation()
        {
        	alert.alert_landingpage();
        	alert.delete();
        	alert.dismiss_alert();;
        	
        }
        @Test
        public void Alert_dialog_text()
        {
        	alert.alert_landingpage();
        	alert.delete();
        	alert.alert_text();
        	
        }
        
        @Test
        public void prevent_deletion_if_alreadt_deleted()
        {
        	alert.alert_landingpage();
        	alert.before_click_delete_text();
        	alert.delete();
        	alert.accept_alert();
        	alert.after_click_delete_text();
        	
        }
}

