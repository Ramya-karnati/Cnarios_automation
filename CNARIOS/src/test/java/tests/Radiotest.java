package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.annotations.TestInstance;

import Pages.Radio;

public class Radiotest {
          WebDriver driver;
          Radio radio;
          
          @BeforeClass
          public void start()
          {
        	  driver= new ChromeDriver();
        	  radio= new Radio(driver);
        			  
          }
          
          @Test
          public void partial_correct_answer()
          {
        	  radio.radio_landingpage();
        	  radio.radiobutton_click(2);
        	  radio.radiobutton_click(6);
        	  radio.radiobutton_click(11);
        	  radio.submit_button();
        	  radio.partial_score_check();
        	  radio.pass_check();
        	  
          }
          @Test
          public void All_correct_answer()
          {
        	  radio.radio_landingpage();
        	  radio.radiobutton_click(2);
        	  radio.radiobutton_click(6);
        	  radio.radiobutton_click(11);
        	  radio.radiobutton_click(15);
        	  radio.submit_button();
        	  radio.all_score_check();
        	  radio.pass_check();
        	  
          }
          
//          @Test
//          public void All_incorrect_answer()
//          {
//        	  radio.radio_landingpage();
//        	  radio.radiobutton_click(2);
//        	  radio.radiobutton_click(6);
//        	  radio.radiobutton_click(11);
//        	  radio.radiobutton_click(15);
//        	  radio.submit_button();
//        	  radio.all_incorrect_score_check();
//        	  radio.pass_check();
//        	  
          
          
          
}


