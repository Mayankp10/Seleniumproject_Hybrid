package Demo.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import sele.AbstractComponent.AbstractComponent;

public class confirmPage extends AbstractComponent{
	
    WebDriver driver;
	
	public confirmPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	@FindBy(css=".hero-primary")
	WebElement confirm;
	
	public String getConfirmationMessage() {
		return confirm.getText();
	}

}
