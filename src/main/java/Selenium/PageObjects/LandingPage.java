package Selenium.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Selenium.PageObjects.ProductCatelog;
import Selenium.AbstractComponent.AbstractComponent;

public class LandingPage extends AbstractComponent {
	WebDriver driver;
	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	//Page Factory
	@FindBy(css="input[id=userEmail]")
	WebElement userEmail;
	
	@FindBy(css="input[id=userPassword]")
	WebElement userPassword;
	
	@FindBy(css="input[id=login]")
	WebElement submit;
	
	public ProductCatelog landingApplication(String Email, String Password) {
		userEmail.sendKeys(Email);
		userPassword.sendKeys(Password);
		submit.click();
		ProductCatelog component = new ProductCatelog(driver);
		return component;
	}
	
	public void goTo() {
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	}
}
