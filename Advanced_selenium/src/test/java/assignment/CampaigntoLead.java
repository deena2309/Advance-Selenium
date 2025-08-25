package assignment;

import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;
import config.BaseClass;
import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertiesFileUtility;
import genericUtility.WebDriverUtility;
import pom.AddLead;
import pom.CreateCampaignPage;
import pom.HomePage;
import pom.LoginPage;

public class CampaigntoLead {

	public static void main(String[] args) throws EncryptedDocumentException, IOException, InterruptedException {
		
		PropertiesFileUtility plib = new PropertiesFileUtility();
		ExcelUtility elib = new ExcelUtility();
		WebDriverUtility wlib = new WebDriverUtility();
		JavaUtility jlib = new JavaUtility();
		
		//Read from Properties file
		String BROWSER = plib.togetDatafromPropertiesFile("browser");
		String URL = plib.togetDatafromPropertiesFile("url");
		String USERNAME = plib.togetDatafromPropertiesFile("username");
		String PASSWORD = plib.togetDatafromPropertiesFile("password");
		//Read from excel file
		String CAMPAIGN_NAME = elib.toReadDatafromExcelFile("CreateCampaign", 1, 2);
		String TARGETSIZE = elib.toReadDatafromExcelFile("CreateCampaign", 1, 3);
		//String cmpname=	CAMPAIGN_NAME+jlib.getRandomNumber();	
			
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
			//Login
			driver.get(URL);
			LoginPage login= new LoginPage(driver);
			login.getUN().sendKeys(USERNAME);
			login.getPWD().sendKeys(PASSWORD);
			login.getLoginBtn().click();
			
			//click on create campaign button
			HomePage hp = new HomePage(driver);
			hp.getCreateCampaign().click();
					
			//Enter details
			CreateCampaignPage cp = new CreateCampaignPage(driver);
			cp.getCampaignName().sendKeys(CAMPAIGN_NAME);
			cp.getTargetsize().clear();
			cp.getTargetsize().sendKeys(TARGETSIZE);
			cp.getCreatecampaignBtn().click();
					
			//validation
			WebElement toast = hp.getToastmsg();
			wlib.waitforVisibilityofElement(driver, toast);
			String msg = toast.getText();
			Assert.assertEquals(msg,"Campaign "+ CAMPAIGN_NAME +" Successfully Added" );
		
			
		//Read from excel file
		String LEAD_NAME = elib.toReadDatafromExcelFile("CreateLeads", 1, 2);
		String COMAPNY = elib.toReadDatafromExcelFile("CreateLeads", 1, 3);
		String LEAD_SOURCE = elib.toReadDatafromExcelFile("CreateLeads", 1, 4);
		String INDUSTRY = elib.toReadDatafromExcelFile("CreateLeads", 1, 5);
		String PHONE = elib.toReadDatafromExcelFile("CreateLeads", 1, 6);
		String LEAD_STATUS = elib.toReadDatafromExcelFile("CreateLeads", 1, 7);
		Thread.sleep(5000);
		//Click on Leads
		hp.getLeadsBtn().click();
		hp.getCreateLeads().click();
		
		//Enter Details
		AddLead lead = new AddLead(driver);
		lead.getLeadname().sendKeys(LEAD_NAME);
		lead.getCompany().sendKeys(COMAPNY);
		lead.getLeadsource().sendKeys(LEAD_SOURCE);
		lead.getIndustry().sendKeys(INDUSTRY);
		lead.getPhone().sendKeys(PHONE);
		lead.getLeadstatus().sendKeys(LEAD_STATUS);
		lead.getAddBtn().click();
		String parent = driver.getWindowHandle();
		wlib.switchtoWindow(driver);
		WebElement d1 = driver.findElement(By.id("search-criteria"));
		Select s1= new Select(d1);
		s1.selectByVisibleText("Campaign Name");
		driver.findElement(By.id("search-input")).sendKeys(CAMPAIGN_NAME);
		driver.findElement(By.xpath("//button[text()='Select']")).click();
		driver.switchTo().window(parent);
		lead.getCreatelead().click();
		
		//validation
		WebElement toast1 = hp.getToastmsg();
		wlib.waitforVisibilityofElement(driver, toast1);
		String msg1 = toast1.getText();
		Assert.assertEquals(msg1,"Lead "+ LEAD_NAME +" Successfully Added" );	
		
		driver.quit();
	}
	
}
	
		

	


