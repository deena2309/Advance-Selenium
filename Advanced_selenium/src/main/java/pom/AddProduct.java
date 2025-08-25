package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddProduct {
	
	WebDriver driver;
	public AddProduct(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);	
	}
	
	@FindBy(name = "productName")
	private WebElement productName;
	
	@FindBy(name = "productCategory")
	private WebElement productCategory;
	
	@FindBy(name = "quantity")
	private WebElement Quantity;
	
	@FindBy(name = "price")
	private WebElement Price;
	
	@FindBy(name = "vendorId")
	private WebElement Vendor;
	
	@FindBy(xpath = "//button[text()='Add']")
	private WebElement addProductBtn;
	
	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getProductName() {
		return productName;
	}

	public WebElement getProductCategory() {
		return productCategory;
	}

	public WebElement getQuantity() {
		return Quantity;
	}

	public WebElement getPrice() {
		return Price;
	}

	public WebElement getVendor() {
		return Vendor;
	}

	public WebElement getAddProductBtn() {
		return addProductBtn;
	}
	
	
	

}
