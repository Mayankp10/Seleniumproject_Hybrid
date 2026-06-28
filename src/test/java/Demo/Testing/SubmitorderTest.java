package Demo.Testing;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Demo.Testing.TestComponents.BaseTest;
import Demo.pageobjects.LandingPage;
import Demo.pageobjects.OrderPage;
import Demo.pageobjects.ProductCatalogue;
import Demo.pageobjects.cartPage;
import Demo.pageobjects.checkOutPage;
import Demo.pageobjects.confirmPage;

public class SubmitorderTest extends BaseTest{

	String prouctName = "ZARA COAT 3";
	@Test(dataProvider="getData", groups="Purchase")
	public void submitOrder(HashMap<String,String> input) throws IOException  {

		
		
		ProductCatalogue productCat = page.ApplicationLogin(input.get("email"), input.get("password"));

		List<WebElement> products = productCat.getProductList();
		productCat.addToCart(input.get("productName"));
		cartPage cartpage = productCat.goToCartPage();
		
		Boolean match = cartpage.VerifyProductDisplay(input.get("productName"));
		Assert.assertTrue(match);
		checkOutPage checkpage = cartpage.checkOut();
		checkpage.selectCountry("india");
		confirmPage confirmpage = checkpage.submitOrder();
		String confirmMesaage = confirmpage.getConfirmationMessage();
		Assert.assertTrue(confirmMesaage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		
	}
	@Test(dependsOnMethods= {"submitOrder"})
	public void OrderHistoryTest() {
		ProductCatalogue productCat = page.ApplicationLogin("mynkp123@gmail.com", "Mynkp@123");
		OrderPage orderspage = productCat.goToOrderPage();
		Assert.assertTrue(orderspage.VerifyOrderDisplay(prouctName));
		
	}
	
	
	@DataProvider
	public Object[][] getData() throws IOException {
		
//		HashMap <String,String>map = new HashMap<String,String>();
//		map.put("email", "mynkp123@gmail.com");
//		map.put("password", "Mynkp@123");
//		map.put("productName", "ZARA COAT 3");
//		
//		HashMap <String,String>map1 = new HashMap<String,String>();
//		map1.put("email", "shetty@gmail.com");
//		map1.put("password", "Iamking@000");
//		map1.put("productName", "ADIDAS ORIGINAL");
		List<HashMap<String,String>> data = getJsonDataToMap("C:\\Users\\Nilesh\\eclipse-workspace\\Testing\\src\\test\\java\\Mayank\\data\\PurchaseOrder.json");
		return new Object[][] {{data.get(0)},{data.get(1)}};
	}
	
//	@DataProvider
//	public Object[][] getData() {
//		return new Object[][] {{"mynkp123@gmail.com","Mynkp@123","ZARA COAT 3"},{"shetty@gmail.com","Iamking@000","ADIDAS ORIGINAL"}};
//	}
	
	

}
