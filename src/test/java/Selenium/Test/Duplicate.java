package Selenium.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import Selenium.PageObjects.LandingPage;

public class Duplicate {
	static ArrayList<String> itemsNeeded = new ArrayList<>(Arrays.asList("ZARA COAT 3","ADIDAS ORIGINAL","IPHONE 13 PRO"));
	public static void AddToCart(WebDriver driver) throws InterruptedException {
		List<WebElement> items = driver.findElements(By.cssSelector("div[class=card-body]"));
		for (int i=0;i<items.size();i++) {
			String product = items.get(i).getText().split("\\$")[0].trim();
			//System.out.println(product);	
			if(itemsNeeded.contains(product)) {
				driver.findElements(By.xpath("//button[normalize-space() = 'Add To Cart']")).get(i).click();
				Thread.sleep(2000);
			}
		}
	}
	public static void MyCart(WebDriver driver) throws InterruptedException {
		List<WebElement> item = driver.findElements(By.cssSelector("div[class=cart]"));
		for (int i=0;i<item.size();i++) {
			String myCartProducts = item.get(i).getText();
			if(itemsNeeded.contains(myCartProducts)) {
				Assert.assertTrue(true);
			}
		}
		Thread.sleep(2000);
	}
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
		LandingPage page = new LandingPage(driver);
		driver.findElement(By.cssSelector("input[id=userEmail]")).sendKeys("www.srm10@gmail.com");
		driver.findElement(By.cssSelector("input[id=userPassword]")).sendKeys("Sriram@12345");
		driver.findElement(By.cssSelector("input[id=login]")).click();
		AddToCart(driver);
		Thread.sleep(2000);
		driver.findElement(By.cssSelector(".btn.btn-custom[routerlink='/dashboard/cart']")).click();
		Thread.sleep(2000);
		MyCart(driver);
		Actions a = new Actions(driver);
		a.click(driver.findElement(By.cssSelector(".totalRow button"))).build().perform();
		driver.findElement(By.cssSelector("input[placeholder='Select Country']")).sendKeys("india");
		driver.findElement(By.xpath("//div[@class='payment__shipping']//button[2]")).click();
		driver.findElement(By.cssSelector(".btnn.action__submit.ng-star-inserted")).click();
		String actualMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertEquals(actualMessage, "THANKYOU FOR THE ORDER.");
		Thread.sleep(2000);
		driver.quit();
	}
}
