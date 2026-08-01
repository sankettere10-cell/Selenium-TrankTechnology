package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class ContactUs {

	private WebDriver driver;
	private Actions act;
	
	@FindBy(xpath = "//ul[@class='cm-flex-type-2']//a[normalize-space()='Contact us']")
	WebElement contactUs;
	@FindBy(xpath = "//form[@class='cm-home-contact-form cm-form box-shadow-1 otp-form']//input[@placeholder='Your Name']")
	WebElement name;
	@FindBy(xpath = "//input[@class='form-control email-input']")
	WebElement email;
	@FindBy(xpath = "//form[@class='cm-home-contact-form cm-form box-shadow-1 otp-form']//input[@placeholder='Your Company']")
	WebElement company;
	@FindBy(xpath = "//div[@class='cm-form-field']//select[@name='service']")
	WebElement service;
	@FindBy(xpath = "//form[@class='cm-home-contact-form cm-form box-shadow-1 otp-form']//input[@placeholder='Your Phone']")
	WebElement phone;
	@FindBy(xpath = "//form[@class='cm-home-contact-form cm-form box-shadow-1 otp-form']//textarea[@placeholder='Message']")
	WebElement message;
	@FindBy(xpath = "//input[@name='contact']")
	WebElement submit;
	
	public ContactUs(WebDriver driver) {
		this.driver = driver;
		this.act = new Actions(driver);
		 PageFactory.initElements(driver, this);
	}
	
	public void fillContactForm(String name, String email, String company, String phone, String message) throws InterruptedException {
		contactUs.click();
		this.name.sendKeys(name);
		this.email.sendKeys(email);
		this.company.sendKeys(company);
		Select drp = new Select(service);
		drp.selectByVisibleText("Web Development");
		this.phone.sendKeys(phone);
		this.message.sendKeys(message);
		Thread.sleep(2000);
		submit.click();
	}
}
