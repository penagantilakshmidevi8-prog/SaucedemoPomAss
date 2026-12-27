package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class productspage {
	 
	WebDriver driver;
	
	//By AddToCart = By.xpath("//*[@id=\"add-to-cart-sauce-labs-backpack\"]");
	By AddToCart = By.cssSelector(".btn.btn_primary.btn_small.btn_inventory");
	By clickonCart=By.className("shopping_cart_link");
	
	public productspage(WebDriver driver) {
		this.driver=driver;
		
	}
	public void productadded() {
		driver.findElement(AddToCart).click();
	}
	public void ClickCart() {
		driver.findElement(clickonCart).click();
	}
	
	

}
