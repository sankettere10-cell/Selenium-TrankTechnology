package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class verticals {

	private WebDriver driver;
	private Actions act;
	// public Actions act = new Actions(driver);

	@FindBy(xpath = "(//i[@class='fa fa-chevron-down'])[2]")
	WebElement vertical;

	@FindBy(xpath = "//strong[text()='Trading']")
	WebElement trd;
	@FindBy(xpath = "//strong[text()='Retail and Ecommerce']")
	WebElement retail;
	@FindBy(xpath = "//strong[text()='Healthcare']")
	WebElement health;
	@FindBy(xpath = "//strong[normalize-space()='Fintech']")
	WebElement finetech;
	@FindBy(xpath = "//strong[normalize-space()='Custom App']")
	WebElement custApp;

	@FindBy(xpath = "(//a[text()='Stock Trading'])[1]")
	WebElement trd1;
	@FindBy(xpath = "(//a[@href='https://www.tranktechnologies.com/paper-trading-app-development-company'])[1]")
	WebElement trd2;
	@FindBy(xpath = "(//a[@href='https://www.tranktechnologies.com/cfd-trading-app-development-company'])[1]")
	WebElement trd3;
	@FindBy(xpath = "(//a[@href='https://www.tranktechnologies.com/stock-trading-development-in-massachusetts'])[1]")
	WebElement trd4;
	@FindBy(xpath = "(//a[@href='https://www.tranktechnologies.com/algo-trading-app-development-company'])[1]")
	WebElement trd5;
	@FindBy(xpath = "(//a[@href='https://www.tranktechnologies.com/custom-trading-software-development-company'])[1]")
	WebElement trd6;
	@FindBy(xpath = "(//a[@href='https://www.tranktechnologies.com/webportal-trading-development'])[1]")
	WebElement trd7;

	@FindBy(xpath = "(//a[@href='https://www.tranktechnologies.com/ecommerce-web-development-company'])[1]")
	WebElement retail1;
	@FindBy(xpath = "(//a[@href='https://www.tranktechnologies.com/ecommerce-app-development'])[1]")
	WebElement retail2;

	@FindBy(xpath = "(//a[@href='https://www.tranktechnologies.com/diet-and-nutrition-app-developement'])[1]")
	WebElement health1;
	@FindBy(xpath = "(//a[@href='https://www.tranktechnologies.com/health-tracking-app'])[1]")
	WebElement health2;

	@FindBy(xpath = "//ul[@class='cm-flex cm-flex-wrap']//a[contains(text(),'Pos Software')]")
	WebElement finetech1;
	@FindBy(xpath = "//ul[@class='cm-flex cm-flex-wrap']//a[normalize-space()='Crypto']")
	WebElement finetech2;

	@FindBy(xpath = "//ul[@class='cm-flex cm-flex-wrap']//a[contains(text(),'Desktop App')]")
	WebElement custApp1;
	@FindBy(xpath = "//ul[@class='cm-flex cm-flex-wrap']//a[@class='mm-active'][normalize-space()='HRM Development']")
	WebElement custApp2;
	@FindBy(xpath = "//ul[@class='cm-flex cm-flex-wrap']//a[@class='mm-active'][normalize-space()='CRM Development']")
	WebElement custApp3;
	@FindBy(xpath = "//ul[@class='cm-flex cm-flex-wrap']//a[@class='mm-active'][normalize-space()='ERP App Development']")
	WebElement custApp4;
	@FindBy(xpath = "//ul[@class='cm-flex cm-flex-wrap']//a[@class='mm-active'][normalize-space()='Travel']")
	WebElement custApp5;
	@FindBy(xpath = "//ul[@class='cm-flex cm-flex-wrap']//a[@class='mm-active'][normalize-space()='E-Learning']")
	WebElement custApp6;
	@FindBy(xpath = "//ul[@class='cm-flex cm-flex-wrap']//a[@class='mm-active'][normalize-space()='Dating App Development']")
	WebElement custApp7;
	@FindBy(xpath = "//ul[@class='cm-flex cm-flex-wrap']//a[@class='mm-active'][normalize-space()='Real Estate']")
	WebElement custApp8;
	@FindBy(xpath = "//ul[@class='cm-flex cm-flex-wrap']//a[@class='mm-active'][normalize-space()='CRM Development USA']")
	WebElement custApp9;

	public verticals(WebDriver driver) {
		this.driver = driver;
		this.act = new Actions(driver);
		PageFactory.initElements(driver, this);
	}

	public void verticalmousehover() {
		act.moveToElement(vertical).perform();
	}

	public void tradingmousehover() {
		act.moveToElement(trd).perform();

	}

	public void retailmousehover() {
		act.moveToElement(retail).perform();

	}

	public void healthlmousehover() {
		act.moveToElement(health).perform();

	}

	public void finetechmousehover() {
		act.moveToElement(finetech).perform();
	}

	public void cutomapphmousehover() {
		act.moveToElement(custApp).perform();
	}

//	WebElement trd_list[] = { trd1, trd2, trd3, trd4, trd5, trd6, trd7 };
//	WebElement retail_list[] = { retail1, retail2 };
//	WebElement health_list[] = { health1, health2 };
//	WebElement finetech_list[] = { finetech1, finetech2 };
	// WebElement custApp_list[] = { custApp1, custApp2, custApp3, custApp4,
	// custApp5, custApp6, custApp7, custApp8,
	// custApp9 };

	public void clicktrd() throws InterruptedException {
		WebElement trd_list[] = { trd1, trd2, trd3, trd4, trd5, trd6, trd7 };
		for (int i = 0; i < trd_list.length; i++) {
			verticalmousehover();
			tradingmousehover();
			trd_list[i].click();
			driver.navigate().back();
		}
	}

	public void clickretail() {
		WebElement retail_list[] = { retail1, retail2 };
		for (int i = 0; i < retail_list.length; i++) {
			verticalmousehover();
			retailmousehover();
			retail_list[i].click();
			driver.navigate().back();
		}
	}

	public void clickhealth() {
		WebElement health_list[] = { health1, health2 };
		for (int i = 0; i < health_list.length; i++) {
			verticalmousehover();
			healthlmousehover();
			health_list[i].click();
			driver.navigate().back();
		}
	}

	public void clickfinetech() {
		WebElement finetech_list[] = { finetech1, finetech2 };
		for (int i = 0; i < finetech_list.length; i++) {
			verticalmousehover();
			finetechmousehover();
			finetech_list[i].click();
			driver.navigate().back();
		}
	}

	public void clickcustApp() {
		WebElement custApp_list[] = { custApp1, custApp2, custApp3, custApp4, custApp5, custApp6, custApp7, custApp8,
				custApp9 };

		for (int i = 0; i < custApp_list.length; i++) {
			verticalmousehover();
			cutomapphmousehover();
			custApp_list[i].click();
			driver.navigate().back();
		}

	}
}