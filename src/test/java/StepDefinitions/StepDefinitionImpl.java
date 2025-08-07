package StepDefinitions;

import java.io.IOException;

import Selenium.AbstractComponent.AbstractComponent;
import Selenium.PageObjects.Cart;
import Selenium.PageObjects.CheckOut;
import Selenium.PageObjects.FinalPageValidations;
import Selenium.PageObjects.ProductCatelog;
import Selenium.TestComponents.BaseTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitionImpl extends BaseTest {
	public ProductCatelog component;
	public FinalPageValidations obj2;
	public AbstractComponent obj3;
	@Given("I landed on Ecommerce page")
	public void I_landed_on_Ecommerce_page() throws IOException {
		launchApplication();
	}
	@Given("^Logged in with (.+) and (.+)$")
	public void logged_in_with_email_and_password(String email, String password) {
		component = page.landingApplication(email , password);
	}
	@When("I checkout and submit the order")
	public void When_I_checkout_and_submit_the_order() throws InterruptedException {
		Cart clickingCart = component.AddToCart();
		clickingCart.clickingOnCart();
		CheckOut obj = component.MyCart();
		obj2 = obj.CheckOutOrders();
	}
	@Then("I verify the message")
	public void I_verify_the_message() {
		obj3 = obj2.pageValidation(driver);
	}
	@Then("I do quit the browser")
	public void I_do_quit_browser() {
		obj3.driverQuit();
	}
}
