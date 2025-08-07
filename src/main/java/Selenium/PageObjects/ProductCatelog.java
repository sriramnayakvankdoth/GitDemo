package Selenium.PageObjects;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Selenium.AbstractComponent.AbstractComponent;

public class ProductCatelog extends AbstractComponent {

    WebDriver driver;

    public ProductCatelog(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "div[class=card-body]")
    List<WebElement> list;

    @FindBy(xpath = "//button[normalize-space() = 'Add To Cart']")
    List<WebElement> Cart;

    @FindBy(css = "div[class=cart]")
    List<WebElement> myCarts;

    static ArrayList<String> itemsNeeded = new ArrayList<>(Arrays.asList("ZARA COAT 3", "ADIDAS ORIGINAL", "IPHONE 13 PRO"));

    public Cart AddToCart() throws InterruptedException {
        for (int i = 0; i < list.size(); i++) {
            String product = list.get(i).getText().split("\\$")[0].trim();
            if (itemsNeeded.contains(product)) {
                Cart.get(i).click();
                AbstractComponent.timeOuts();
            }
        }
        return new Cart(driver);
    }

    public CheckOut MyCart() throws InterruptedException {
        for (int i = 0; i < myCarts.size(); i++) {
            String myCartProducts = myCarts.get(i).getText();
            if (itemsNeeded.contains(myCartProducts)) {
                //Assert.assertTrue(true);
            }
        }
        AbstractComponent.timeOuts();
        return new CheckOut(driver);
    }
}
