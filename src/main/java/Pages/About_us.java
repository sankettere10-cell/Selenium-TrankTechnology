package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class About_us {

	private WebDriver driver;
	private Actions act;
	
	@FindBy(xpath = "//a[normalize-space()='About us']")
	WebElement aboutUs;
	
	@FindBy(xpath = "//a[normalize-space()='Web Development']")
	WebElement webDev;
	@FindBy(xpath = "//a[normalize-space()='CMS Website Development']")
	WebElement cmsDev;
	@FindBy(xpath = "//a[contains(text(),'eCommerce Development')]")
	WebElement ecomDev;
	@FindBy(xpath = "//a[normalize-space()='Custom Web Portal Development']")
	WebElement customWebDev;
	@FindBy(xpath = "//a[normalize-space()='UI UX Design']")
	WebElement uiUxDev;
	@FindBy(xpath = "//a[normalize-space()='Mobile App Design']")
	WebElement mobileAppDev;
	@FindBy(xpath = "//a[normalize-space()='Responsive Web Design']")
	WebElement responsiveWebDev;
	@FindBy(xpath = "//a[normalize-space()='Brand Identity Design']")
	WebElement brandIdentityDev;
	@FindBy(xpath = "//body/footer[@class='cm-footer-container cm-gray-bg']/div[@class='cm-footer-bottom']/div[@class='cm-page-center cm-lr-pad']/div[@class='cm-footer-links-wrapper cm-flex-type-1']/div[2]/ul[1]/li[1]/a[1]")
	WebElement appDev;
	@FindBy(xpath = "//a[normalize-space()='iOS App Development']")
	WebElement iosAppDev;
	@FindBy(xpath = "//a[@href='https://www.tranktechnologies.com/android-mobile-app-development-company']")
	WebElement androidAppDev;
	@FindBy(xpath = "//a[normalize-space()='Hybrid Mobile App Development']")
	WebElement hybridAppDev;
	@FindBy(xpath = "//a[normalize-space()='Cross-Platform App Development']")
	WebElement crossPlatformAppDev;
	@FindBy(xpath = "//a[normalize-space()='Progressive Web App Development']")
	WebElement progressiveWebAppDev;
	@FindBy(xpath = "//a[normalize-space()='Graphic Design']")
	WebElement graphicDesignDev;
	@FindBy(xpath = "//a[normalize-space()='Logo Design']")
	WebElement logoDesignDev;
	@FindBy(xpath = "//a[normalize-space()='Banner Design']")
	WebElement bannerDesignDev;
	@FindBy(xpath = "//a[normalize-space()='Packaging Design']")
	WebElement packagingDesignDev;
	@FindBy(xpath = "//a[normalize-space()='Business cards Design']")
	WebElement businessCardsDesignDev;
	
	public About_us(WebDriver driver) {
		this.driver = driver;
		this.act = new Actions(driver);
		PageFactory.initElements(driver, this);
	}
			
	public void clickAboutUs() {
		aboutUs.click();
		WebElement[] elements = {webDev, cmsDev, ecomDev, customWebDev, uiUxDev, mobileAppDev, responsiveWebDev, brandIdentityDev, appDev, iosAppDev, androidAppDev, hybridAppDev, crossPlatformAppDev, progressiveWebAppDev, graphicDesignDev, logoDesignDev, bannerDesignDev, packagingDesignDev, businessCardsDesignDev};
		for(WebElement element : elements) {
			System.out.println(element.getText());
			element.click();
			driver.navigate().back();
		}
	}
	
	
	
}
