package campaign;

import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import config.BaseClass;
import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertiesFileUtility;
import genericUtility.WebDriverUtility;
import pom.CreateCampaignPage;
import pom.HomePage;
import pom.LoginPage;
@Listeners(Listener.Listenerimplementation.class)
public class CampaignTest extends BaseClass
{
	@Test(groups = "smoke")
	public void createcampaignwithmandatoryTest() throws EncryptedDocumentException, IOException {
		
		//Read from excel file
		String CAMPAIGN_NAME = elib.toReadDatafromExcelFile("CreateCampaign", 1, 2);
		String TARGETSIZE = elib.toReadDatafromExcelFile("CreateCampaign", 1, 3);
		//String cmpname=	CAMPAIGN_NAME+jlib.getRandomNumber();		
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
	}
	@Test(groups = "regression")
	public void createcampaignwtihstatusTest() throws EncryptedDocumentException, IOException {
		
		//Read from excel file
		String CAMPAIGN_NAME = elib.toReadDatafromExcelFile("CreateCampaign", 1, 2);		
		String TARGETSIZE = elib.toReadDatafromExcelFile("CreateCampaign", 1, 3);
		String CAMPAIGNSTATUS = elib.toReadDatafromExcelFile("CreateCampaign", 1, 4);
		//String cmpname=	CAMPAIGN_NAME+jlib.getRandomNumber();
		//create campaign with status
		HomePage hp = new HomePage(driver);
		hp.getCreateCampaign().click();
		
		//Enter Details
		CreateCampaignPage cp = new CreateCampaignPage(driver);
		cp.getCampaignName().sendKeys(CAMPAIGN_NAME);
		cp.getTargetsize().clear();
		cp.getTargetsize().sendKeys(TARGETSIZE);
		cp.getStatus().sendKeys(CAMPAIGNSTATUS);
		cp.getCreatecampaignBtn().click();
		
		//Validation
		WebElement toast = hp.getToastmsg();
		wlib.waitforVisibilityofElement(driver, toast);
		String msg = toast.getText();
		Assert.assertEquals(msg,"Campaign "+ CAMPAIGN_NAME+" Successfully Added" );	
	}
	@Test(groups = "smoke")
	public void createcampaignwithexpecteddateTest() throws EncryptedDocumentException, IOException {
		
		//Read from excel file
		String CAMPAIGN_NAME = elib.toReadDatafromExcelFile("CreateCampaign", 1, 2);
		String TARGETSIZE = elib.toReadDatafromExcelFile("CreateCampaign", 1, 3);	
		//String cmpname=	CAMPAIGN_NAME+jlib.getRandomNumber();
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
		Assert.assertEquals(msg,"Campaign "+ CAMPAIGN_NAME+" Successfully Added" );
	}

}
