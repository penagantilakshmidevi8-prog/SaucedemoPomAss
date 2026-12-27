package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.productspage;

public class LoginTest {

		WebDriver driver;
		
		@BeforeMethod
		public void setup() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");
		
		}
		@Test(priority = 1)
		public void verifyLogin() {
		LoginPage Login=new LoginPage(driver);
		
		Login.enterUsername("standard_user");
		Login.enterPassword("secret_sauce");
		Login.clickloginbtn();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		 boolean visible = driver.findElement(By.className("inventory_item_name")).isDisplayed();
         Assert.assertTrue(visible, "Inventory item is not displayed after login");
         
         System.out.println("login is Sucessfull");
        
		}
		@Test(priority = 2)
		public void addproducts() {
			
			LoginPage Login = new LoginPage(driver);

	        Login.enterUsername("standard_user");

	        Login.enterPassword("secret_sauce");

	        Login.clickloginbtn();
	        
			productspage product=new productspage(driver);
			product.productadded();
			product.ClickCart();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
			System.out.println("product added sucefully");
			String actualName = driver.findElement(By.className("inventory_item_name")).getText();
			Assert.assertEquals( actualName,"Sauce Labs Backpack");
			System.out.println("Product name verified successfully");
		}
         @AfterMethod
         public void tearDown() {

             if (driver != null) {
                 driver.quit();
             }
  }
}