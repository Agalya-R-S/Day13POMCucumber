package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import base.TestBase;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductListPage;

public class Def1
{
	WebDriver driver;
	LoginPage loginPage;
	ProductListPage listPage;
	CartPage cartPage;
	CheckoutPage chkOutPage;
	
	public Def1()
	{
		driver = TestBase.getDriver();
		loginPage =  new LoginPage(driver);
		listPage =  new ProductListPage(driver);
		cartPage = new CartPage(driver);
		chkOutPage = new CheckoutPage(driver);		
	}
	
	//Before Scenario
	@Given("User is on login page")
	public void user_is_on_login_page() 
	{
		TestBase.openUrl("https://www.saucedemo.com/");
	}
	
	@When("User enters {string} and {string}")
	public void user_enters_and(String strUser, String strPwd)
	{
		loginPage.loginIntoApp(strUser, strPwd);
	}
	
	@Then("User should be on Home Page")
	public void user_should_be_on_home_page()
	{
	      Assert.assertTrue(listPage.isHeaderDisplayed());
	}
	
	//ADD TO CART
	@When("User add item to cart")
	public void user_add_item_to_cart()
	{
		listPage.addItems("Sauce Labs Backpack", "Sauce Labs Onesie");
		
	}
	
	@Then("Item must be added")
	public void item_must_be_added() 
	{
		listPage.navigateToCartPage();
		Assert.assertTrue(cartPage.isItemsAdded());
	}
	
	
	//DELETE ITEM	
		@Given("Cart must have items")
		public void cart_must_have_items()
		{
			Assert.assertTrue(cartPage.isItemsAdded());
		}
		
		@When("User delete an item")
		public void user_delete_an_item()
		{
			cartPage.deleteItems("Sauce Labs Onesie");
		}
		
		@Then("Should delete item from cart")
		public void should_delete_item_from_cart()
		{
		    
		}
		
	//CART PAGE
	@Given("User is on Cart Page")
	public void user_is_on_cart_page() 
	{
		listPage.navigateToCartPage();
	}
	
	@When("User do checkout")
	public void user_do_checkout() throws InterruptedException 
	{
		cartPage.chkOutOrder();
	}
	
	@Then("Should navigate to Checkout page")
	public void should_navigate_to_checkout_page() 
	{
		chkOutPage.addressPage("Agalya", "S", "45454");
		chkOutPage.orderInfor();
		//Add assertion
	}
	
	
	
}
