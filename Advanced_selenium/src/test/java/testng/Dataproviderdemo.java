package testng;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Dataproviderdemo
{
	@Test(dataProvider = "logindetails")
	public void login(String username, String password) {
		System.out.println(username + " == " + password);
	}
	
	@DataProvider
	public Object[][] logindetails() {
		Object[][] objarr = new Object[3][2];
		objarr[0][0] = "amruta";
		objarr[0][1] = "a123";
		objarr[1][0] = "vidya";
		objarr[1][1] = "v123";
		objarr[2][0] = "deena";
		objarr[2][1] = "d123";
		
		return objarr;
		
	}

}
