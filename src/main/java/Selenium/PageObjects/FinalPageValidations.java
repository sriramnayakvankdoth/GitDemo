package Selenium.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
//import org.testng.Assert;

import Selenium.AbstractComponent.AbstractComponent;

public class FinalPageValidations {
	
WebDriver driver;
	
	public FinalPageValidations(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//h1[normalize-space()='Thankyou for the order.']")
	WebElement message;
	
	public AbstractComponent pageValidation(WebDriver driver) {
		String actualMessage = message.getText();
		//Assert.assertEquals(actualMessage, "THANKYOU FOR THE ORDER.");
		AbstractComponent obj3 = new AbstractComponent(driver);
		return obj3;
	}

}
