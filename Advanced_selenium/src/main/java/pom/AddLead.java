package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddLead {
	WebDriver driver;
	public AddLead(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);	
	}
	
	@FindBy(name = "name")
	private WebElement leadname;
	
	@FindBy(name = "company")
	private WebElement company;
	
	@FindBy(name = "leadSource")
	private WebElement leadsource;
	
	@FindBy(name = "industry")
	private WebElement industry;
	
	@FindBy(name = "phone")
	private WebElement phone;
	
	@FindBy(name = "leadStatus")
	private WebElement leadstatus;
	
	@FindBy(name = "rating")
	private WebElement rating;
	
	@FindBy(xpath="(//button[@type='button'])[2]")
	private WebElement addBtn;
	
	@FindBy(xpath="//button[text()='Create Lead']")
	private WebElement createlead;
	
	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getLeadname() {
		return leadname;
	}

	public WebElement getCompany() {
		return company;
	}

	public WebElement getLeadsource() {
		return leadsource;
	}

	public WebElement getIndustry() {
		return industry;
	}

	public WebElement getPhone() {
		return phone;
	}

	public WebElement getLeadstatus() {
		return leadstatus;
	}
	
	public WebElement getRating() {
		return rating;
	}

	public WebElement getAddBtn() {
		return addBtn;
	}

	public WebElement getCreatelead() {
		return createlead;
	}
	

}
