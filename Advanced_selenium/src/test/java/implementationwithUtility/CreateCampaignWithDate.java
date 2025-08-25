package implementationwithUtility;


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
		driver.findElement(By.id("username")).sendKeys(USERNAME);
		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		driver.findElement(By.name("campaignName")).sendKeys(CAMPAIGN_NAME);
		WebElement size = driver.findElement(By.name("targetSize"));
		size.clear();
		size.sendKeys(TARGETSIZE);
		
		driver.findElement(By.name("expectedCloseDate")).sendKeys(jlib.togetRequiredDate(30));
		
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		WebElement toast = driver.findElement(By.xpath("//div[@role='alert']"));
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
		WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
		wlib.ClickonWebelement(driver, icon);
		driver.findElement(By.xpath("//div[text()='Logout ']")).click();
		driver.close();

	}
		
}


