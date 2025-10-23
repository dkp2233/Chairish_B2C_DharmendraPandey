package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class WelcomePage {
	WebDriver driver;

	public WelcomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "//span[contains(text(),'Log In')]")
	private WebElement logInDropDown;

	@FindBy(xpath = "//ul[@id='js-account-nav-items']/descendant::a[text()='Log In']")
	private WebElement loginLink;

	public WebElement getLogInDropDown() {
		return logInDropDown;
	}

	public WebElement getLoginLink() {
		return loginLink;
	}

	public void gotoLogin() throws InterruptedException {
		logInDropDown.click();
		Actions ac=new Actions(driver);
		ac.moveToElement(loginLink).perform();
		Thread.sleep(3000);
		loginLink.click();
	}

}
