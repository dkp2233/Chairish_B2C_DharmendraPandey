package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MyAccountPage {
	WebDriver driver;
	public MyAccountPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//a[text()='My Shop']")
	private WebElement ShopLink;
	
	@FindBy(xpath="//li[@class='nav-item']/a[text()='Favorites']")
	private WebElement FavoriteLink;
	
	@FindBy(xpath="//li[@class='nav-item']/a[text()='Dashboard']")
	private WebElement DashBoardLink;
	
	@FindBy(xpath="//li[@class='nav-item']/a[text()='Messages']")
	private WebElement myMessageLink;
	
	@FindBy(xpath="//li[@class='nav-item']/a[text()='My Listings']")
	private WebElement ListingsLink;
	
	@FindBy(xpath="//li[@class='nav-item']/a[text()='My Sales History']")
	private WebElement SalesHistoryLink;
	
	@FindBy(xpath="//a[text()='My Purchases']")
	private WebElement PurchaseLink;
	
	@FindBy(xpath="//li[@class='nav-item']/a[text()='Settings']")
	private WebElement SettingsLink;
	public WebElement getShopLink() {
		return ShopLink;
	}

	public WebElement getFavoriteLink() {
		return FavoriteLink;
	}

	public WebElement getDashBoardLink() {
		return DashBoardLink;
	}

	public WebElement getMyMessageLink() {
		return myMessageLink;
	}

	public WebElement getListingsLink() {
		return ListingsLink;
	}

	public WebElement getSalesHistoryLink() {
		return SalesHistoryLink;
	}

	public WebElement getPurchaseLink() {
		return PurchaseLink;
	}

	public WebElement getSettingsLink() {
		return SettingsLink;
	}

	
}
