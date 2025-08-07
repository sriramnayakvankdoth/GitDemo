package Selenium.AbstractComponent;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;


public class AbstractComponent {
	WebDriver driver;

	public AbstractComponent(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public static void timeOuts() throws InterruptedException {
		Thread.sleep(2000);
	}
	public AbstractComponent driverQuit() {
		driver.quit();
		return null;
	}

}
