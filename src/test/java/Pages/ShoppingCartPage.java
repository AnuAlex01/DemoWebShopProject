package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ShoppingCartPage {
	WebDriver driver;
	public ShoppingCartPage(WebDriver driver) {
		this.driver=driver;
	}
	By product=By.linkText("Build your own cheap computer");
	By addToCart=By.id("add-to-cart-button-72");
	By shoppingCart=By.linkText("Shopping cart");
	public void selectProduct() {
		driver.findElement(product).click();
	}
	public void clickAddToCart() {
		driver.findElement(addToCart).click();
	}
	public void openCart() {
		driver.findElement(shoppingCart).click();
	}

}
