package config;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertiesFileUtility;
import genericUtility.WebDriverUtility;
import pom.HomePage;
import pom.LoginPage;

public class BaseClass 
{
	public WebDriver driver = null;
	public static WebDriver sdriver = null;
	public PropertiesFileUtility plib = new PropertiesFileUtility();
	public WebDriverUtility wlib = new WebDriverUtility();
	public ExcelUtility elib = new ExcelUtility();
	public JavaUtility jlib = new JavaUtility();
	
	@BeforeSuite(groups = {"smoke","regression"})
	public void beforesuite() {
		System.out.println("establish Db connection");
	}
	
	@BeforeTest(groups = {"smoke","regression"})
	public void beforeTest() {
		System.out.println("pre-condition");
	}
	

	@BeforeClass(groups = {"smoke","regression"})
	public void beforeclass() throws IOException {
		//String BROWSER= browser;
		String BROWSER = plib.togetDatafromPropertiesFile("browser");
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
		sdriver=driver;//passing driver reference to static driver variable
		driver.manage().window().maximize();
		wlib.waitforPagetoLoad(driver);
	}
	
	@BeforeMethod(groups = {"smoke","regression"})
	public void beforemethod() throws IOException {
		String URL = plib.togetDatafromPropertiesFile("url");
		String USERNAME = plib.togetDatafromPropertiesFile("username");
		String PASSWORD = plib.togetDatafromPropertiesFile("password");
		driver.get(URL);
		LoginPage login= new LoginPage(driver);
		login.getUN().sendKeys(USERNAME);
		login.getPWD().sendKeys(PASSWORD);
		login.getLoginBtn().click();	
	}
	
	@AfterMethod(groups = {"smoke","regression"})
	public void aftermethod() {
		HomePage hp = new HomePage(driver);
		WebElement icon = hp.getUsericon();
		wlib.ClickonWebelement(driver, icon);
		hp.getLogout().click();	
	}
	
	@AfterClass(groups = {"smoke","regression"})
	public void afterclass() {
		driver.quit();
	}
	
	@AfterTest(groups = {"smoke","regression"})
	public void aftertest() {
		System.out.println("post-condition");
	}
	
	@AfterSuite(groups = {"smoke","regression"})
	public void aftersuite() {
		System.out.println("close Db connection");
	}

}
