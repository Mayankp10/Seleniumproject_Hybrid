package Demo.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import sele.AbstractComponent.AbstractComponent;

public class ProductCatalogue extends AbstractComponent {

    WebDriver driver;

    public ProductCatalogue(WebDriver driver) {
        super(driver);
        // initialization
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = ".mb-3")
    List<WebElement> products;

    @FindBy(css = ".ng-animating")
    WebElement spinner;

    // driver.findElement(By.cssSelector(".ng-animating"))
    By productsBy = By.cssSelector(".mb-3");
    By addCart = By.cssSelector(".card-body button:last-of-type");
    By toastMessage = By.xpath("//div[@id='toast-container']");

    public List<WebElement> getProductList() {
        waitForElement(productsBy);
        return products;
    }

    public WebElement getProductByName(String productName) {
        WebElement prod = getProductList().stream()
                .filter(product -> product.findElement(By.cssSelector("b")).getText().equals(productName))
                .findFirst().orElse(null);
        return prod;
    }

    public void addToCart(String productName) {
        WebElement prod = getProductByName(productName);
        prod.findElement(addCart).click();
        waitForElement(toastMessage);
        waitForDissappearElement(spinner);
    }
}
