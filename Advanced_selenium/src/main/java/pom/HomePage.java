package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage 
{
	WebDriver driver;
	
	public HomePage(WebDriver driver) 
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);	
	}
	
	@FindBy(xpath = "//a[text()='Campaigns']")
	private WebElement campaignBtn;
	
	@FindBy(xpath = "//a[text()='Products']")
	private WebElement productBtn;
	
	@FindBy(xpath="//a[text()='Leads']")
	private WebElement leadsBtn;
	
	@FindBy(xpath = "//span[text()='Create Campaign']")
	private WebElement createCampaign;
	
	@FindBy(xpath = "//span[text()='Add Product']")
	private WebElement AddProduct;
	
	@FindBy(xpath="//span[text()='Create Lead']")
	private WebElement createLead;
	
	@FindBy(xpath = "//div[@role='alert']")
	private WebElement toastmsg;
	
	@FindBy(xpath="//button[@aria-label='close']")
	private WebElement closemsg;
	
	@FindBy(xpath = "//div[@class='user-icon']")
	private WebElement usericon;
	
	@FindBy(xpath = "//div[text()='Logout ']")
	private WebElement logout;

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getCampaignBtn() {
		return campaignBtn;
	}

	public WebElement getProductBtn() {
		return productBtn;
	}
	
	public WebElement getLeadsBtn() {
		return leadsBtn;
	}

	public WebElement getCreateCampaign() {
		return createCampaign;
	}

	public WebElement getAddProduct() {
		return AddProduct;
	}
	
	public WebElement getCreateLeads() {
		return createLead;
	}

	public WebElement getToastmsg() {
		return toastmsg;
	}

	public WebElement getClosemsg() {
		return closemsg;
	}

	public WebElement getUsericon() {
		return usericon;
	}

	public WebElement getLogout() {
		return logout;
	}

	
	
}
