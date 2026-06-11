package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WishlistPage {
	WebDriver driver;
	public WishlistPage(WebDriver driver) {
		this.driver=driver;
	}
	By product=By.linkText("Smartphone");
	By addToWishList=By.id("add-to-wishlist-button-43");
	By wishList=By.partialLinkText("Wishlist");
	By electronics=By.linkText("Electronics");
	By cellphones=By.linkText("Cell phones");
	public void selectProduct() {
		driver.findElement(product).click();
	}
	public void clickAddToWishList() {
		driver.findElement(addToWishList).click();
	}
	public void openWishlist() {
		driver.findElement(wishList).click();
	}
	public void openElectronics() {
		driver.findElement(electronics).click();
	}
	public void openCellPhones() {
		driver.findElement(cellphones).click();
	}
}
