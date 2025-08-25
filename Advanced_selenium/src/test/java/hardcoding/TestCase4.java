package hardcoding;


import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TestCase4 {

	public static void main(String[] args) 
	{
		System.setProperty("webdriver.edge.driver", "C:\\Users\\jdeen\\OneDrive\\Desktop\\Software\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://49.249.28.218:8098/");
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		driver.findElement(By.name("campaignName")).sendKeys("Daniel");
		WebElement size = driver.findElement(By.name("targetSize"));
		size.clear();
		size.sendKeys("4");
		
		Date d= new Date();
		SimpleDateFormat s1 = new SimpleDateFormat("dd-MM-yyyy");
		s1.format(d);
		Calendar cal = s1.getCalendar();
		cal.add(cal.DAY_OF_MONTH, 30);
		String date = s1.format(cal.getTime());
		driver.findElement(By.name("expectedCloseDate")).sendKeys(date);
		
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
		WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
		Actions act= new Actions(driver);
		act.moveToElement(icon).click().perform();
		driver.findElement(By.xpath("//div[text()='Logout ']")).click();
		driver.close();

	}
		
}


