package hardcoding;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Testcase2 {

	public static void main(String[] args) 
	{
		//ChromeOptions opt = new ChromeOptions();
		//opt.addArguments("disable-notifications");
		//WebDriver driver = new ChromeDriver(opt);
		System.setProperty("webdriver.edge.driver", "C:\\Users\\jdeen\\OneDrive\\Desktop\\Software\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("http://49.249.28.218:8098/");
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		driver.findElement(By.name("campaignName")).sendKeys("Jason");
		driver.findElement(By.name("campaignStatus")).sendKeys("pass");
		WebElement size = driver.findElement(By.name("targetSize"));
		size.clear();
		size.sendKeys("3");
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		WebElement toast = driver.findElement(By.xpath("//div[@role='alert']"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(toast));
		String msg = toast.getText();
		if(msg.contains("Jason"))
		{
			System.out.println("Campaign Created");
		}
		else
		{
			System.out.println("Campaign not Created");
		}
		WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
		Actions act= new Actions(driver);
		act.moveToElement(icon).click().perform();
		driver.findElement(By.xpath("//div[text()='Logout ']")).click();
		driver.close();

	}
}


