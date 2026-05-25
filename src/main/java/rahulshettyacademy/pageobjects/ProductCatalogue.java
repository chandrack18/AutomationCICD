package rahulshettyacademy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import rahulsheetyacademy.AbastractComponents.AbstractComponent;

public class ProductCatalogue extends AbstractComponent{
	
	WebDriver driver;
	
	public void goTo() {
		driver.get("https://rahulshettyacademy.com/client");
	}
	
	public ProductCatalogue(WebDriver driver) {
		
		super(driver);
		//initialization 
		this.driver = driver;
		PageFactory.initElements(driver, this); // this will initials all the elements 
	}
	
	
	@FindBy(css=".mb-3") //this will construct like driver.findElement
	List<WebElement> products;
	@FindBy(css=".ng-animating") 
	WebElement spinner;
	
		
	By productsBy = By.cssSelector(".mb-3");
	By addToCart = By.cssSelector(".card-body button:last-of-type");
	By toastMessage = By.cssSelector("#toast-container");

	
	public List<WebElement> getProductList() {
		waitForElementToAppear(productsBy);
		return products;
	}
	
	public WebElement getProductByName(String productName) {
		
		WebElement prod = getProductList().stream().filter(product -> 
		product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
		return prod;
		
	}
	
	public void addProductToCart(String productName) throws InterruptedException {
		WebElement prod =  getProductByName(productName);
		
		prod.findElement(addToCart).click();
		waitForElementToAppear(toastMessage);
		waitForElementToDisappear(spinner); // This is where you need to send the actual webelement
		
		
	}
	
	public void checkOut() {
		driver.findElement(By.cssSelector(".totalRow button")).click();
	}
	
	
}

