package product;

import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import config.BaseClass;
import pom.AddProduct;
import pom.HomePage;

@Listeners(Listener.Listenerimplementation.class)
public class CreateProductTest extends BaseClass{
	@Test
	public void createproductwithmandatoryTest() throws EncryptedDocumentException, IOException {
		
		//Read from excel file
		String PRODUCT_NAME = elib.toReadDatafromExcelFile("CreateProduct", 1, 2);
		String prodname = PRODUCT_NAME + jlib.getRandomNumber();
		//String DROPDOWN1 = elib.toReadDatafromExcelFile("CreateProduct", 1, 3);
		String QUANTITY = elib.toReadDatafromExcelFile("CreateProduct", 1, 4);
		String PRICE = elib.toReadDatafromExcelFile("CreateProduct", 1, 5);
		//String DROPDOWN2 = elib.toReadDatafromExcelFile("CreateProduct", 1, 6);
		
		
		//Create Product
		HomePage hp = new HomePage(driver);
		hp.getProductBtn().click();
		hp.getAddProduct().click();
		
		//Enter product details
		AddProduct prod = new AddProduct(driver);
		prod.getProductName().sendKeys(prodname);
		wlib.select(prod.getProductCategory(), 2);
		prod.getQuantity().clear();
		prod.getQuantity().sendKeys(QUANTITY);
		prod.getPrice().clear();
		prod.getPrice().sendKeys(PRICE);
		wlib.select(prod.getVendor(), 5);
		prod.getAddProductBtn().click();
		
		//Validation
		WebElement toast = hp.getToastmsg();
		wlib.waitforVisibilityofElement(driver, toast);
		String msg = toast.getText();
		Assert.assertEquals(msg,"Product "+ prodname +" Successfully Added" );
	}

}
