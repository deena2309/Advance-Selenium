package testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertion {
	@Test
	public void demo() {
		String expectedresult = "Demo Web ";
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		String actualresult = driver.getTitle();
		
		Assert.assertEquals(actualresult, expectedresult);
		System.out.println("step1");
		System.out.println("step2");
		driver.close();
	}

}
