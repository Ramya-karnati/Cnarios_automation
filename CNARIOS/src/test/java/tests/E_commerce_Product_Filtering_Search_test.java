package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Pages.E_commerce_Product_Filtering_Search;


public class E_commerce_Product_Filtering_Search_test{
    WebDriver driver;
    
        E_commerce_Product_Filtering_Search E; 
     
     @BeforeClass
     public void start()
     {
    	 driver= new ChromeDriver();
    	 E= new E_commerce_Product_Filtering_Search(driver);
    			 
     }
     @Test
     public void Filter_products_by_category()
     {
    	 E.landingpage();
    	 E.select_electronics();
    	 E.electronic_text();
     }
     
     @Test
     public void Filter_products_by_minimum_rating()
     {
    	 E.landingpage();
    	 E.rating();
    	 
     }
     @Test
     public void Show_only_in_stock_products()
     {
    	 E.landingpage();
    	 E.instock();
     
     }
     @Test
     public void Reset_filters()
     {
    	 E.landingpage();
    	 E.reset_filters();
     }
    
    
     
}
