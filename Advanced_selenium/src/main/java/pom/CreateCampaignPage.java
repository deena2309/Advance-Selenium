package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateCampaignPage 
{
	WebDriver driver;
	public CreateCampaignPage(WebDriver driver) 
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);	
	}
	
	@FindBy(name = "campaignName")
	private WebElement campaignName;

	@FindBy(name = "campaignStatus")
	private WebElement status;
	
	@FindBy(name = "targetSize")
	private WebElement Targetsize;
	
	@FindBy(name = "expectedCloseDate")
	private WebElement expectedCloseDate;
	
	@FindBy(xpath = "//button[text()='Create Campaign']")
	private WebElement createcampaignBtn;

	public WebElement getCampaignName() {
		return campaignName;
	}

	public WebElement getStatus() {
		return status;
	}

	public WebElement getTargetsize() {
		return Targetsize;
	}

	public WebElement getExpectedCloseDate() {
		return expectedCloseDate;
	}

	public WebElement getCreatecampaignBtn() {
		return createcampaignBtn;
	}
}
