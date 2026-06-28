package Demo.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import sele.AbstractComponent.AbstractComponent;

public class LandingPage extends AbstractComponent{

	WebDriver driver;
	public LandingPage(WebDriver driver) {
		
		super(driver);
		//initialization
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	
	
	//PageFactory
	@FindBy(id="userEmail")
	WebElement user;
	
	@FindBy(id="userPassword")
	WebElement pass;
	
	@FindBy(id="login")
	WebElement submit;
	
	@FindBy(css="[class*='flyInOut']")
	WebElement errorMessage;
	
	public ProductCatalogue ApplicationLogin(String email, String password) {
		user.sendKeys(email);	
		pass.sendKeys(password);
		submit.click();
		ProductCatalogue productCat = new ProductCatalogue(driver);
		return productCat;
		}
	
	public String geterrorMessage() {
		waitForWebElement(errorMessage);
		return  errorMessage.getText();
	}
	
	public void goTo() {
		driver.get("https://rahulshettyacademy.com/client");
	}
	
	

}
