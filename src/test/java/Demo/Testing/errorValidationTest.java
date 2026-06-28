package Demo.Testing;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Demo.Testing.TestComponents.BaseTest;
import Demo.pageobjects.ProductCatalogue;
import Demo.pageobjects.cartPage;

public class errorValidationTest extends BaseTest {

    @Test(groups = {"ErrorHandling"}, retryAnalyzer = Demo.Testing.TestComponents.Retry.class)
    public void LoginerrorValidation() throws IOException {

        String productName = "ZARA COAT 3";

        ProductCatalogue productCat = page.ApplicationLogin("mynkp123@gmail.com", "Mynkp@123");
        page.geterrorMessage();
        Assert.assertEquals("Incorrect email password.", page.geterrorMessage());
    }

    @Test
    public void submitOrder() throws IOException {

        String productName = "ZARA COAT 3";

        ProductCatalogue productCat = page.ApplicationLogin("mynkp123@gmail.com", "Mynkp@123");

        List<WebElement> products = productCat.getProductList();
        productCat.addToCart(productName);
        cartPage cartpage = productCat.goToCartPage();

        Boolean match = cartpage.VerifyProductDisplay("ZARA COAT 33");
        Assert.assertFalse(match);
    }
}
