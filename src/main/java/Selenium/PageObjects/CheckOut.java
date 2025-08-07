package Selenium.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Selenium.PageObjects.FinalPageValidations;

public class CheckOut {
	WebDriver driver;
	public CheckOut(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "(//button[@type='button'])[2]")
	WebElement checkOutPage;
	
	@FindBy(css = "input[placeholder='Select Country']")
	WebElement selectCountry;
	
	@FindBy(xpath = "//div[@class='payment__shipping']//button[2]")
	WebElement India;
	
	@FindBy(xpath = "//a[normalize-space()='Place Order']")
	WebElement Submit;
	
	public FinalPageValidations CheckOutOrders() {
		Actions a = new Actions(driver);
		a.click(checkOutPage).build().perform();
		selectCountry.sendKeys("india");
		India.click();
		Submit.click();
		FinalPageValidations obj2 = new FinalPageValidations(driver);
		return obj2;
	}
	

}
