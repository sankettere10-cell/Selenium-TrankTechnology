package Test;

import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.verticals;

public class vertical_test extends BaseTest {

	

	@Test
	public void trading_test() throws InterruptedException {
		verticals v = new verticals(driver);
		v.clicktrd();
	}

	@Test
	public void Retail_test() {
		verticals v = new verticals(driver);
		v.clickretail();
	}

	@Test
	public void Health_test() {
		verticals v = new verticals(driver);
		v.clickhealth();
	}

	@Test
	public void Finetech_test() {
		verticals v = new verticals(driver);
		v.clickfinetech();
	}

	@Test
	public void CustApp_test() {
		verticals v = new verticals(driver);
		v.clickcustApp();
	}

}
