package Selenium.Test;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Selenium.AbstractComponent.AbstractComponent;
import Selenium.PageObjects.Cart;
import Selenium.PageObjects.CheckOut;
import Selenium.PageObjects.FinalPageValidations;
import Selenium.PageObjects.ProductCatelog;
import Selenium.TestComponents.Retry;
import Selenium.TestComponents.BaseTest;

public class SingleTest2 extends BaseTest {
	@Test(dataProvider = "Credentials", retryAnalyzer= Retry.class)
	public void submitOrder(String email, String password) throws IOException, InterruptedException {
		ProductCatelog component = page.landingApplication(email , password);
		Cart clickingCart = component.AddToCart();
		clickingCart.clickingOnCart();
		CheckOut obj = component.MyCart();
		FinalPageValidations obj2 = obj.CheckOutOrders();
		AbstractComponent obj3 = obj2.pageValidation(driver);
		obj3.driverQuit();
	}
	
		@DataProvider(name = "Credentials")
		public static Object[][] getData() {
			Object [][] data = new Object[3][2];
			data[0][0] = "www.srm10@gmail.com";
			data[0][1] = "Sriram@12345";
			
			data[1][0] = "www.srm10@gmail.com";
			data[1][1] = "Sriram@12345";
			
			data[2][0] = "www.srm10@gmail.com";
			data[2][1] = "Sriram@12345";
			return data;
	}
	
}