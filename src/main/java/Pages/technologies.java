package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class technologies {

	private WebDriver driver;
	private Actions act;
	
	@FindBy(xpath = "//a[normalize-space()='Technologies']")
	WebElement technologies;
	@FindBy(xpath = "//strong[normalize-space()='eCommerce Development']")
	WebElement ecomDev;
	@FindBy(xpath="//strong[normalize-space()='Mobile App Development']")
	WebElement mobileDev;
	@FindBy(xpath=" //ul[@class='cm-flex cm-flex-wrap']//a[normalize-space()='Codeigniter Development']")
	WebElement codeigniterDev;
	@FindBy(xpath="//ul[@class='cm-flex cm-flex-wrap']//a[normalize-space()='Opencart Development']")
	WebElement opencartDev;
	@FindBy(xpath="//a[normalize-space()='Magento Development']")
	WebElement magentoDev;
	@FindBy(xpath="//ul[@class='cm-flex cm-flex-wrap']//a[normalize-space()='WordPress Development']")
	WebElement wordpressDev;
	@FindBy(xpath="//ul[@class='cm-flex cm-flex-wrap']//a[normalize-space()='Big Commerce']")
	WebElement bigCommerceDev;
	@FindBy(xpath="//ul[@class='cm-flex cm-flex-wrap']//a[normalize-space()='Shopify Development']")
	WebElement shopifyDev;
	@FindBy(xpath="//ul[@class='cm-flex cm-flex-wrap']//a[normalize-space()='CS-Cart Development']")
	WebElement csCartDev;
	@FindBy(xpath="//ul[@class='cm-flex cm-flex-wrap']//a[normalize-space()='Node JS Development']")
	WebElement nodeJsDev;
	@FindBy(xpath="//ul[@class='cm-flex cm-flex-wrap']//a[contains(text(),'Nop')]")
	WebElement nopDev;
	@FindBy(xpath="//ul[@class='cm-flex cm-flex-wrap']//a[normalize-space()='Woo Commerce']")
	WebElement wooCommerceDev;
	@FindBy(xpath="//ul[@class='cm-flex cm-flex-wrap']//a[normalize-space()='Laravel Development']")
	WebElement laravelDev;
	@FindBy(xpath="//ul[@class='cm-flex cm-flex-wrap']//a[normalize-space()='Prestashop Development']")
	WebElement prestashopDev;
	@FindBy(xpath="//ul[@class='cm-flex cm-flex-wrap']//a[normalize-space()='Drupal Development']")
	WebElement drupalDev;
	@FindBy(xpath="//ul[@class='cm-flex cm-flex-wrap']//a[normalize-space()='Wix Development']")
	WebElement wixDev;
	@FindBy(xpath="//ul[@class='cm-flex cm-flex-wrap']//a[normalize-space()='Joomla Development']")
	WebElement joomlaDev;
	@FindBy(xpath="//ul[@class='cm-flex cm-flex-wrap']//a[normalize-space()='React JS Development']")
	WebElement reactJsDev;
	@FindBy(xpath="//ul[@class='cm-flex cm-flex-wrap']//a[normalize-space()='Express JS Development']")
	WebElement expressJsDev;
	
	
	@FindBy(xpath="//a[contains(text(),'React Native Mobile')]")
	WebElement reactNativeMobile;
	@FindBy(xpath="//a[contains(text(),'Enterprise Mobile App')]")
	WebElement enterpriseMobileApp;
	@FindBy(xpath="//ul[@class='cm-flex cm-flex-wrap']//a[contains(text(),'Xamarin Mobile App')]")
	WebElement xamarinMobileApp;
	@FindBy(xpath="//ul[@class='cm-flex cm-flex-wrap']//a[contains(text(),'Kotlin Mobile App')]")
	WebElement kotlinMobileApp;
	@FindBy(xpath="//ul[@class='cm-flex cm-flex-wrap']//a[contains(text(),'Flutter Mobile App')]")
	WebElement flutterMobileApp;
	@FindBy(xpath="//ul[@class='cm-flex cm-flex-wrap']//a[contains(text(),'Ionic App')]")
	WebElement ionicApp;
	@FindBy(xpath="//ul[@class='cm-flex cm-flex-wrap']//a[contains(text(),'Swift App')]")
	WebElement swiftApp;
	@FindBy(xpath="//ul[@class='cm-flex cm-flex-wrap']//a[contains(text(),'Appointment Booking')]")
	WebElement appointmentBooking;
	
	
	public technologies(WebDriver driver) {
	    this.driver = driver;
	    this.act = new Actions(driver);
	    PageFactory.initElements(driver, this);
	}
	
	public void technologiesmousehover() {
		act.moveToElement(technologies).perform();
	}
	
	public void ecomDevmousehover() {
		act.moveToElement(ecomDev).perform();
	}
	
	public void mobileDevmousehover() {
		act.moveToElement(mobileDev).perform();
	}
	
	public void clickecomDev() throws InterruptedException {
		WebElement ecom_list[] = { codeigniterDev, opencartDev, magentoDev, wordpressDev, bigCommerceDev, shopifyDev,
				csCartDev,nodeJsDev, nopDev, wooCommerceDev, laravelDev, prestashopDev, drupalDev, wixDev, joomlaDev,reactJsDev, expressJsDev};
	
		for (int i = 0; i <ecom_list.length ; i++) {
			
			technologiesmousehover();
			Thread.sleep(2000);
			ecomDevmousehover();
			Thread.sleep(2000);
			ecom_list[i].click();
			driver.navigate().back();
		}
	}
	
	public void clickmobileDev() throws InterruptedException {
		WebElement mobile_list[] = { reactNativeMobile, enterpriseMobileApp, xamarinMobileApp, kotlinMobileApp,
				flutterMobileApp, ionicApp, swiftApp, appointmentBooking};
	
		for (int i = 0; i <mobile_list.length ; i++) {
			
			technologiesmousehover();
			Thread.sleep(2000);
			mobileDevmousehover();
			Thread.sleep(2000);
			mobile_list[i].click();
			driver.navigate().back();
		}
	}

	
	
	
}
