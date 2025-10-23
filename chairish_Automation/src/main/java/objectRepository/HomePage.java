package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	WebDriver driver;

	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[@class='js-account-display-name account-display-name']")
	private WebElement myAccountDropDown;

	@FindBy(xpath = "//button[contains(text(),'Log Out')]")
	private WebElement logOutLink;

	@FindBy(xpath = "//input[@name='q']")
	private WebElement searchTextField;

	@FindBy(xpath = "//a[@class='logo']")
	private WebElement homePageIcon;
	
	@FindBy(xpath="//span[@class='cicon cicon-shoppingbag-stroke']")
	private WebElement cartIconLink;
	
	@FindBy(xpath="//div[text()='My Favorites']")
	private WebElement myFavoritesItem;
	
	
	@FindBy(xpath="//span[@class='cicon cicon-heart-stroke']")
	private WebElement favoritesSectionLink;
	
	
	
	public WebElement getMyFavoritesItem() {
		return myFavoritesItem;
	}

	public WebElement getFavoritesSectionLink() {
		return favoritesSectionLink;
	}

	public WebElement getCartIconLink() {
		return cartIconLink;
	}

	public WebElement getHomePageIcon() {
		return homePageIcon;
	}

	public WebElement getSearchTextField() {
		return searchTextField;
	}

	public WebElement getMyAccountDropDown() {
		return myAccountDropDown;
	}

	public WebElement getLogOutLink() {
		return logOutLink;
	}

	public void logOut() {
		myAccountDropDown.click();
		Actions ac = new Actions(driver);
		ac.moveToElement(logOutLink).perform();
		logOutLink.click();
	}

	
}
