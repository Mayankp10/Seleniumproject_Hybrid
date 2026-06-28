package Demo.pageobjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import sele.AbstractComponent.AbstractComponent;

public class cartPage extends AbstractComponent{
	
	WebDriver driver;
	
	public cartPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(css=".cartSection h3")
	List<WebElement> productTitles;
	
	@FindBy(xpath="//button[normalize-space()='Checkout']")
	WebElement checkoutEle;
	
	public boolean VerifyProductDisplay(String productName) {
		Boolean match = productTitles.stream().anyMatch(cartProd->cartProd.getText().equalsIgnoreCase(productName));
		return match;
	}
	
	public checkOutPage checkOut() {
		checkoutEle.click();
		return new checkOutPage(driver);
	}

	
	

}
