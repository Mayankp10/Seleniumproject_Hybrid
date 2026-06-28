package Mynk.stepDefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import Demo.Testing.TestComponents.BaseTest;
import Demo.pageobjects.LandingPage;
import Demo.pageobjects.ProductCatalogue;
import Demo.pageobjects.cartPage;
import Demo.pageobjects.checkOutPage;
import Demo.pageobjects.confirmPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitionImplementation extends BaseTest{
	
	public LandingPage page;
	public ProductCatalogue productCat;
	public confirmPage confirmpage;
	@Given("Given I landed on Ecommerce Page")
	public void I_landed_on_Ecommerce_Page() throws IOException {
		
		page = launchApplication();
	}
	
	
	@Given("^Given Logged in with username (.+) and Password (.+)$")
	
	public void Logged_in_with_username_and_Password(String username, String password) {
		ProductCatalogue productCat = page.ApplicationLogin(username, password);
		
	}
	
	@When("^I add product (.+) to cart$")
	public void I_add_product_to_cart(String Pname) {
		List<WebElement> products = productCat.getProductList();
		productCat.addToCart(Pname);
		
	}
	
	@When("^CheckOut (.+) and submit the order$")
	public void CheckOut_and_submit_the_order(String Pname) {
cartPage cartpage = productCat.goToCartPage();
		
		Boolean match = cartpage.VerifyProductDisplay(Pname);
		Assert.assertTrue(match);
		checkOutPage checkpage = cartpage.checkOut();
		checkpage.selectCountry("india");
		confirmpage = checkpage.submitOrder();
	}
	
	@Then("{String } message is displayed on confirmation page")
	public void message_displayed_confirmation_page(String string) {
		String confirmMesaage = confirmpage.getConfirmationMessage();
		Assert.assertTrue(confirmMesaage.equalsIgnoreCase(string));
		
		driver.close();
	}
	
	
		
	

}
