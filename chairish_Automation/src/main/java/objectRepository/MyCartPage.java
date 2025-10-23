package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MyCartPage {
	WebDriver driver;
	public MyCartPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	@FindBy(xpath="//a[@id='id-js-cart-link']")
	private WebElement myCartLink;
	
	@FindBy(xpath="//div[@class='checkout-actions']")
	private WebElement myCheckOut;
	public WebElement getMyCartLink() {
		return myCartLink;
	}

	public WebElement getMyCheckOut() {
		return myCheckOut;
	}
	
	

}
