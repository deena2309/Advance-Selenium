package implementationwithUtility;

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
		driver.findElement(By.id("username")).sendKeys(USERNAME);
		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		
		//Create Product
		driver.findElement(By.xpath("//a[text()='Products']")).click();
		driver.findElement(By.xpath("//span[text()='Add Product']")).click();
		driver.findElement(By.name("productName")).sendKeys(PRODUCT_NAME + jlib.getRandomNumber());
		WebElement d1 = driver.findElement(By.name("productCategory"));
		wlib.select(DROPDOWN1, d1);
		WebElement qt = driver.findElement(By.name("quantity"));
		qt.clear();
		qt.sendKeys(QUANTITY);
		WebElement p = driver.findElement(By.name("price"));
		p.clear();
		p.sendKeys(PRICE);
		WebElement d2 = driver.findElement(By.name("vendorId"));
		wlib.select(DROPDOWN2, d2);
		
		driver.findElement(By.xpath("//button[text()='Add']")).click();
		WebElement toast = driver.findElement(By.xpath("//div[@role='alert']"));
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
		WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
		wlib.ClickonWebelement(driver, icon);
		driver.findElement(By.xpath("//div[text()='Logout ']")).click();
		driver.close();

	}

}
