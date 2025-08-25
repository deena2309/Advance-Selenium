package testng;


import org.testng.annotations.Test;

public class SampleTest {
	@Test
	public void loginTest() {
		String value = System.getProperty("username");
		System.out.println(value);
	}

}
