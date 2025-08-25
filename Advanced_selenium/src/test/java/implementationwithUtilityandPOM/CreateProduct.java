package implementationwithUtilityandPOM;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertiesFileUtility;
import genericUtility.WebDriverUtility;
import pom.AddProduct;
import pom.HomePage;
import pom.LoginPage;

public class CreateProduct {

	public static void main(String[] args) throws IOException 
	{
		PropertiesFileUtility plib = new PropertiesFileUtility();
		ExcelUtility elib = new ExcelUtility();
		JavaUtility jlib = new JavaUtility();
		WebDriverUtility wlib = new WebDriverUtility();
		
		//Read from Properties file
		String BROWSER = plib.togetDatafromPropertiesFile("browser");
		String URL = plib.togetDatafromPropertiesFile("url");
		String USERNAME = plib.togetDatafromPropertiesFile("username");
		String PASSWORD = plib.togetDatafromPropertiesFile("password");
		
		//Read from excel file
		String PRODUCT_NAME = elib.toReadDatafromExcelFile("CreateProduct", 1, 2);
		String DROPDOWN1 = elib.toReadDatafromExcelFile("CreateProduct", 1, 3);
		String QUANTITY = elib.toReadDatafromExcelFile("CreateProduct", 1, 4);
		String PRICE = elib.toReadDatafromExcelFile("CreateProduct", 1, 5);
		String DROPDOWN2 = elib.toReadDatafromExcelFile("CreateProduct", 1, 6);
		
		WebDriver driver = null;
		if(BROWSER.equals("edge"))
				{
					System.setProperty("webdriver.edge.driver", "C:\\Users\\jdeen\\OneDrive\\Desktop\\Software\\msedgedriver.exe");
					driver = new EdgeDriver();
				}
		else if(BROWSER.equals("chrome"))
				{
					driver = new ChromeDriver();
				}
		else if(BROWSER.equals("firefox"))
				{
					driver = new FirefoxDriver();
				}
		
		
		driver.manage().window().maximize();
		wlib.waitforPagetoLoad(driver);
		driver.get(URL);
		//Login
		LoginPage login= new LoginPage(driver);
		login.getUN().sendKeys(USERNAME);
		login.getPWD().sendKeys(PASSWORD);
		login.getLoginBtn().click();
		
		
		//Create Product
		HomePage hp = new HomePage(driver);
		hp.getProductBtn().click();
		hp.getAddProduct().click();
		
		//Enter product details
		AddProduct prod = new AddProduct(driver);
		prod.getProductName().sendKeys(PRODUCT_NAME + jlib.getRandomNumber());
		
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
		if(msg.contains(PRODUCT_NAME))
		{
			System.out.println("Product Created");
		}
		else
		{
			System.out.println("Product not Created");
		}
		//Logout
		WebElement icon = hp.getUsericon();
		wlib.ClickonWebelement(driver, icon);
		hp.getLogout().click();
		driver.close();

	}

}
