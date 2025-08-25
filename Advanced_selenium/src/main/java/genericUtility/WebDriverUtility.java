package genericUtility;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility 
{
	public void waitforPagetoLoad(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	}
	public void waitforVisibilityofElement(WebDriver driver, WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	public void switchToFrame(WebDriver driver,int index) {
		driver.switchTo().frame(index);
	}
	public void switchToFrame(WebDriver driver,String nameorid) {
		driver.switchTo().frame(nameorid);
	}
	public void switchToFrame(WebDriver driver,WebElement Framelement) {
		driver.switchTo().frame(Framelement);
	}
	public void select(WebElement element, int index) {
		Select sel = new Select(element);
		sel.selectByIndex(index);
	}
	public void select(WebElement element, String value) {
		Select sel = new Select(element);
		sel.selectByValue(value);
	}
	public void select(String text , WebElement element) {
		Select sel = new Select(element);
		sel.selectByVisibleText(text);
	}
	public void switchtoAlertandAccept(WebDriver driver) {
		driver.switchTo().alert().accept();
	}
	public void switchtoAlertandDismiss(WebDriver driver) {
		driver.switchTo().alert().dismiss();
	}
	public String switchtoAlertandgetText(WebDriver driver) {
		 String text = driver.switchTo().alert().getText();
		 return text;
	}
	public void switchtoAlertandSendkeys(WebDriver driver, String text) {
		 driver.switchTo().alert().sendKeys(text);
	}
	public void mouseHoveronWebelement(WebDriver driver, WebElement element) {
		Actions act= new Actions(driver);
		act.moveToElement(element).perform();
	}
	public void ClickonWebelement(WebDriver driver, WebElement element) {
		Actions act= new Actions(driver);
		act.moveToElement(element).click().perform();
	}
	public void switchtoWindow(WebDriver driver) {
		String parent = driver.getWindowHandle();
		Set<String> allwindowId = driver.getWindowHandles();
		allwindowId.remove(parent);
		for(String id:allwindowId) {
			driver.switchTo().window(id);
		}	
	}
	public void rightClickonElement(WebDriver driver, WebElement ele) throws AWTException {
		Actions a = new Actions(driver);
		a.moveToElement(ele).contextClick().perform();
		
	}
	public void doubleClickonWebelement(WebDriver driver, WebElement doubleclickbtn) {
		Actions a = new Actions(driver);
		a.doubleClick(doubleclickbtn).perform();
	}
	public void javascriptScrolltoBottom(WebDriver driver) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0,document.body.scrollHeight);");
	}
	public void javascriptScrolltoTop(WebDriver driver, int x, int y) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo("+x+","+y+")");
	}
	public void takeScreenShot(WebDriver driver, String filename) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File loc = new File("./errorshot/"+ filename + ".png");
		FileHandler.copy(temp, loc);
	}
	 public void enterText(WebDriver driver,WebElement element, String text) { 
		 Actions a = new Actions(driver);
		 a.click(element).sendKeys(text).perform();
	    }
	
}
