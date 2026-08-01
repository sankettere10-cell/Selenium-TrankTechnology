package Test;


import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.technologies;
import Pages.About_us;

public class About_us_test  extends BaseTest{
	@Test
	public void aboutUs_test() throws InterruptedException {
		About_us a = new About_us(driver);
		a.clickAboutUs();
	}

}
