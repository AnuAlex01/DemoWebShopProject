package tests;

import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.LoginPage;
import Pages.WishlistPage;

public class WishlistTest extends BaseTest {
	@Test
	public void wishlistTest() throws InterruptedException {
	setup();
	LoginPage loginPage=new LoginPage(driver);
	loginPage.clickLoginLink();
	Thread.sleep(2000);
	loginPage.enterEmail("Your1993_Email@gmail.com");
	loginPage.enterPassword("your_password");
	loginPage.clickLoginButton();
	System.out.println("Login successfull");
	Thread.sleep(2000);
	WishlistPage wishlist=new WishlistPage(driver);
	wishlist.openElectronics();
	Thread.sleep(2000);
	wishlist.openCellPhones();
	Thread.sleep(2000);
	wishlist.selectProduct();
	Thread.sleep(2000);
	System.out.println("Product selected successfully");
	Thread.sleep(2000);
	System.out.println(driver.getCurrentUrl());
	wishlist.clickAddToWishList();
	System.out.println("Product add to wishlist");
	Thread.sleep(5000);
	wishlist.openWishlist();
	System.out.println("Product Added to wishlist successfully");
	tearDown();
}
}
