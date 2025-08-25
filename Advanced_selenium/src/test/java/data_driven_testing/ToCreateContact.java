package data_driven_testing;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.Properties;
import java.util.Set;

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

public class ToCreateContact {

	public static void main(String[] args) throws IOException
	{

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
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(URL);
		driver.findElement(By.id("username")).sendKeys(USERNAME);
		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		//Create Campaign
		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		driver.findElement(By.name("campaignName")).sendKeys("Daniel");
		WebElement tgt = driver.findElement(By.name("targetSize"));
		tgt.clear();
		tgt.sendKeys("3");
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		WebElement toast = driver.findElement(By.xpath("//div[@role='alert']"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(toast));
		String msg = toast.getText();
		if(msg.contains("Daniel"))
		{
			System.out.println("Campaign Created");
		}
		else
		{
			System.out.println("Campaign not Created");
		}
		//Create Contact
		driver.findElement(By.xpath("//a[text()='Contacts']")).click();
		driver.findElement(By.xpath("//span[text()='Create Contact']")).click();
		driver.findElement(By.name("organizationName")).sendKeys("ABCD");
		driver.findElement(By.name("title")).sendKeys("Star");
		driver.findElement(By.name("contactName")).sendKeys("Manager");
		driver.findElement(By.name("mobile")).sendKeys("8823673922");
		driver.findElement(By.xpath("(//button[@type='button'])[2]")).click();
		String p = driver.getWindowHandle();
		Set<String> s = driver.getWindowHandles();
		Iterator<String> itr = s.iterator();
		while(itr.hasNext())
		{
			String f = itr.next();
			driver.switchTo().window(f);
		}
		WebElement d1 = driver.findElement(By.id("search-criteria"));
		Select s1= new Select(d1);
		s1.selectByVisibleText("Campaign Name");
		driver.findElement(By.id("search-input")).sendKeys("Daniel");
		driver.findElement(By.xpath("//button[text()='Select']")).click();
		driver.switchTo().window(p);
		driver.findElement(By.xpath("//button[text()='Create Contact']")).click();
		WebElement toast1 = driver.findElement(By.xpath("//div[@role='alert']"));
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait1.until(ExpectedConditions.visibilityOf(toast1));
		String msg1 = toast1.getText();
		if(msg1.contains("Manager"))
		{
			System.out.println("Contact Created");
		}
		else
		{
			System.out.println("Contact not Created");
		}
		WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
		Actions act= new Actions(driver);
		act.moveToElement(icon).click().perform();
		driver.findElement(By.xpath("//div[text()='Logout ']")).click();
		driver.close();
	}
}


