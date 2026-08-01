package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Blog {

	private WebDriver driver;
	private Actions act;
	
	@FindBy(xpath = "//ul[@class='cm-flex-type-2']//a[normalize-space()='Blog']")
	WebElement blog;
	@FindBy(xpath = "//li[@class='cat-item cat-item-340']//a[normalize-space()='App Development']")
	WebElement appDev;
	@FindBy(xpath = "//a[@href='https://www.tranktechnologies.com/blog/category/artificial-intelligence/']")
	WebElement aiDev;
	@FindBy(xpath = "//a[normalize-space()='Content Marketing']")
	WebElement contentDev;
	@FindBy(xpath = "//a[@href='https://www.tranktechnologies.com/blog/category/crm-development/']")
	WebElement crmDev;
	@FindBy(xpath = "//a[@href='https://www.tranktechnologies.com/blog/category/digital-marketing/']")
	WebElement digitalDev;
	@FindBy(xpath = "//a[@href='https://www.tranktechnologies.com/blog/category/ecommerce-development/']")
	WebElement ecommerceDev;
	@FindBy(xpath = "//a[@href='https://www.tranktechnologies.com/blog/category/email-marketing/']")
	WebElement emailDev;
	@FindBy(xpath = "//a[@href='https://www.tranktechnologies.com/blog/category/graphic-design/']")
	WebElement graphicDev;
	@FindBy(xpath = "//a[normalize-space()='Software & IT Company']")
	WebElement softwareandItDev;
	@FindBy(xpath = "//a[@href='https://www.tranktechnologies.com/blog/category/software-development/']")
	WebElement softwareDev;
	@FindBy(xpath = "//li[@class='cat-item cat-item-342']//a[normalize-space()='UI UX Design']")
	WebElement uiuxDev;
	@FindBy(xpath = "//li[@class='cat-item cat-item-339']//a[normalize-space()='Web Development']")
	WebElement webDev;
	
	public Blog(WebDriver driver) {
		this.driver = driver;
		this.act = new Actions(driver);
		 PageFactory.initElements(driver, this);
	}
	
	
	public void categories() {
		blog.click();
		WebElement [] categories = {appDev, aiDev, contentDev, crmDev, digitalDev, ecommerceDev, emailDev, graphicDev, softwareandItDev, softwareDev, uiuxDev, webDev};
		for(WebElement category : categories) {
			category.click();
			driver.navigate().back();
		}
	}
	
	
}
