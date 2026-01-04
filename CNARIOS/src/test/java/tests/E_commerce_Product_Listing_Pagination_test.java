package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Pages.E_commerce_Product_Listing_Pagination;

public class E_commerce_Product_Listing_Pagination_test {

	WebDriver driver;
	E_commerce_Product_Listing_Pagination E;
	@BeforeClass
	public void start()
	{
		driver = new ChromeDriver();
		 E = new E_commerce_Product_Listing_Pagination(driver);
	}
	@Test
	public void Count_products_ineach_category()
	{
		E.E_commerce_Product_Listing_Pagination_landing_page();
		E.pagination();
	}
	
	@Test
	public void Find_specific_product_and_identify_its_page()
	{
		E.E_commerce_Product_Listing_Pagination_landing_page();
		E.Iterate_through_pages_until_product_is_found("Microsoft Xbox Series X");
	}
}
