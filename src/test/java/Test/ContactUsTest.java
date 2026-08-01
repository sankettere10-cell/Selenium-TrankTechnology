package Test;

import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.ContactUs;

public class ContactUsTest extends BaseTest {
	@Test
	public void contactUs_test() throws InterruptedException {
		ContactUs contactUsPage = new ContactUs(driver);
		contactUsPage.fillContactForm("Sanket Tere", "Sanket@12gmail.com", "1234567890", "Hello", "this is a test message.");
	}

}
