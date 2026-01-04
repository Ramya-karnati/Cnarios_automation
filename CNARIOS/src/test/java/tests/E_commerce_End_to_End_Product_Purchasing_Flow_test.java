package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Pages.E_commerce_End_to_End_Product_Purchasing_Flow;

public class E_commerce_End_to_End_Product_Purchasing_Flow_test {
   WebDriver driver;
   E_commerce_End_to_End_Product_Purchasing_Flow E;
   @BeforeClass
   public void start()
   
   {
	   driver= new ChromeDriver();
	   E = new E_commerce_End_to_End_Product_Purchasing_Flow(driver);
   }

   @Test
   public void 	Add_product_to_cart_and_verify() throws InterruptedException
   {
	   E.E2E_landingpage();
	   Thread.sleep(5000);
	   E.click_product_addto_cart("Smartphone Stand");
	   
   }
   @Test
   public void Increase_and_decrease_product_quantity()
   {
	   E.E2E_landingpage();
	   E.adding_decresing(null);
	   
   }
}
