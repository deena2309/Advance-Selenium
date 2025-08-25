package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Sample {
	@Test (priority = 0)
	public void Createproduct() {
		Reporter.log("Create", true);	
	}
	@Test(priority = 1)
	public void Updateproduct() {
		Reporter.log("Update", true);	
	}
	@Test(priority = 2)
	public void Deleteproduct() {
		Reporter.log("delete", true);	
	}

}
