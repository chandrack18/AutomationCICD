package rahulsheetyacademy.AbastractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.OrderPage;

public class AbstractComponent {
	
	WebDriver driver;
	public AbstractComponent(WebDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(driver, this); // this will initials all the elements 
	}

	
	@FindBy (css = "button[routerlink*='cart']")
	WebElement cartHeader;
	
	@FindBy (css = "button[routerlink*='myorders']")
	WebElement orderHeader;
	
	public void waitForElementToAppear(By findBy) {
		
	WebDriverWait Wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	Wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	}
	
	public void waitForWebElementToAppear(WebElement findBy) {
		
	WebDriverWait Wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	Wait.until(ExpectedConditions.visibilityOf(findBy));
	}
	
	public void waitForElementToDisappear (WebElement ele) throws InterruptedException {
		
		Thread.sleep(1000);
//		WebDriverWait Wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//		Wait.until(ExpectedConditions.invisibilityOf(ele));
	}
	
	public CartPage goToCartPage() {
		cartHeader.click();
		CartPage cartPage = new CartPage(driver);
		return cartPage;
	}
	
	public OrderPage goToOrdersPage() {
		orderHeader.click();
		OrderPage orderPage = new OrderPage(driver);
		return orderPage;
	}
}
