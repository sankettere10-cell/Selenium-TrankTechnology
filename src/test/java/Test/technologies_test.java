package Test;

import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.technologies;



	public class technologies_test extends BaseTest {

		@Test
		public void ecomDev_test() throws InterruptedException {
			technologies t = new technologies(driver);
			t.clickecomDev();
		}

		@Test
		public void mobileDev_test() throws InterruptedException {
			technologies t = new technologies(driver);
			t.clickmobileDev();
		}

		
		
	}

