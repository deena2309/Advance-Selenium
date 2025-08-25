package testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertion {
	@Test
	public void demo() {
		String expectedresult = "Demo Web ";
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		String actualresult = driver.getTitle();
		
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(actualresult, expectedresult);
		System.out.println("step1");
		System.out.println("step2");
		driver.close();
		soft.assertAll();
	}

}
