package implementationOfPropExcel;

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

public class CreateProduct {

	public static void main(String[] args) throws IOException 
	{
		//Read from Properties file
		FileInputStream fis = new FileInputStream("./src\\test\\resources\\commondata.properties");
		Properties prop = new Properties();
		prop.load(fis);
		String BROWSER = prop.getProperty("browser");
		String URL = prop.getProperty("url");
		String USERNAME = prop.getProperty("username");
		String PASSWORD = prop.getProperty("password");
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
		
		//Read from excel file
		FileInputStream fis1 = new FileInputStream("./src\\test\\resources\\Ex.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		Sheet sh = wb.getSheet("CreateProduct");
		String PRODUCT_NAME = sh.getRow(1).getCell(2).getStringCellValue();	
		String DROPDOWN1 = sh.getRow(1).getCell(3).getStringCellValue();
		String QUANTITY = sh.getRow(1).getCell(4).getStringCellValue();
		String PRICE = sh.getRow(1).getCell(5).getStringCellValue();
		String DROPDOWN2 = sh.getRow(1).getCell(6).getStringCellValue();
		
		Random ran = new Random();
		int randomcount = ran.nextInt(100);
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(URL);
		driver.findElement(By.id("username")).sendKeys(USERNAME);
		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		
		//Create Product
		driver.findElement(By.xpath("//a[text()='Products']")).click();
		driver.findElement(By.xpath("//span[text()='Add Product']")).click();
		driver.findElement(By.name("productName")).sendKeys(PRODUCT_NAME + randomcount);
		WebElement d1 = driver.findElement(By.name("productCategory"));
		Select s1= new Select(d1);
		s1.selectByVisibleText(DROPDOWN1);
		WebElement qt = driver.findElement(By.name("quantity"));
		qt.clear();
		qt.sendKeys(QUANTITY);
		WebElement p = driver.findElement(By.name("price"));
		p.clear();
		p.sendKeys(PRICE);
		WebElement d2 = driver.findElement(By.name("vendorId"));
		Select s2= new Select(d2);
		s2.selectByVisibleText(DROPDOWN2);
		
		driver.findElement(By.xpath("//button[text()='Add']")).click();
		WebElement toast = driver.findElement(By.xpath("//div[@role='alert']"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(toast));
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
		Actions act= new Actions(driver);
		act.moveToElement(icon).click().perform();
		driver.findElement(By.xpath("//div[text()='Logout ']")).click();
		driver.close();

	}

}
