package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {
	WebDriver driver;
	public ProductPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//button[contains(text(),'Add To Cart')]")
	private WebElement addToCartLink;
	
	@FindBy(xpath="//button[@class='btn btn-mao btn-default-outline ']")
	private WebElement makeAnOfferLink;
	
	@FindBy(xpath="(//button[contains(text(),'Message Seller')])[position()=1]")
	private WebElement messageToSellerLink;
	
	
	@FindBy(xpath="//div[@class='checkout-actions']")
	private WebElement checkOutLink;
	
	@FindBy(xpath="//button[@class='btn btn-danger']")
	private WebElement reviewOfferButton;
	
	
	
	
	public WebElement getReviewOfferButton() {
		return reviewOfferButton;
	}

	public WebElement getCheckOutLink() {
		return checkOutLink;
	}

	public WebElement getAddToCartLink() {
		return addToCartLink;
	}

	public WebElement getMakeAnOfferLink() {
		return makeAnOfferLink;
	}

	public WebElement getMessageToSellerLink() {
		return messageToSellerLink;
	}
	
	

}
