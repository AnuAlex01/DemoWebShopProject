package tests;

import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.LoginPage;
import Pages.ShoppingCartPage;

public class ShoppingCartTest extends BaseTest {
	@Test
	public void loginTets()throws InterruptedException {
		LoginPage loginPage=new LoginPage(driver);
		loginPage.clickLoginLink();
		Thread.sleep(2000);
		loginPage.enterEmail("Your1993_Email@gmail.com");
		loginPage.enterPassword("your_password");
		loginPage.clickLoginButton();
		System.out.println("Login Successfull");
		Thread.sleep(2000);
		ShoppingCartPage cart=new ShoppingCartPage(driver);
		cart.selectProduct();
		Thread.sleep(2000);
		System.out.println("Product selected successfully");
		cart.clickAddToCart();
		Thread.sleep(2000);
		cart.openCart();
		Thread.sleep(2000);
		System.out.println("Product Added to cart successfully");
	}

}
