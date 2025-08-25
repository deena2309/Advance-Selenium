package implementationwithUtilityandPOM;


import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.Properties;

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
import org.openqa.selenium.support.ui.WebDriverWait;

import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertiesFileUtility;
import genericUtility.WebDriverUtility;
import pom.CreateCampaignPage;
import pom.HomePage;
import pom.LoginPage;

public class CreateCampaignWithDate {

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
		String CAMPAIGN_NAME = elib.toReadDatafromExcelFile("CreateCampaign", 1, 2);
		String TARGETSIZE = elib.toReadDatafromExcelFile("CreateCampaign", 1, 3);	
		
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
		
		//Create campaign with expected close date
		HomePage hp = new HomePage(driver);
		hp.getCreateCampaign().click();
		
		//Enter details
		CreateCampaignPage cp = new CreateCampaignPage(driver);
		cp.getCampaignName().sendKeys(CAMPAIGN_NAME);
		cp.getTargetsize().clear();
		cp.getTargetsize().sendKeys(TARGETSIZE);
		cp.getExpectedCloseDate().sendKeys(jlib.togetRequiredDate(30));
		cp.getCreatecampaignBtn().click();
		
		//Validation
		WebElement toast = hp.getToastmsg();
		wlib.waitforVisibilityofElement(driver, toast);
		String msg = toast.getText();
		if(msg.contains(CAMPAIGN_NAME))
		{
			System.out.println("Campaign Created");
		}
		else
		{
			System.out.println("Campaign not Created");
		}
		
		//Logout
		WebElement icon = hp.getUsericon();
		wlib.ClickonWebelement(driver, icon);
		hp.getLogout().click();
		driver.close();
	}
		
}


