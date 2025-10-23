package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PaymentPage {
	WebDriver driver;
	public PaymentPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}

	@FindBy(xpath="//div[@class='js-payment-method-stripe payment-method-stripe payment-method']/descendant::span[@class='radio-input']")
	private WebElement creditOrDebitPaymentCartRadioButton;
	
	
	@FindBy(xpath="//div[@class='paypal-radio-payment-wrapper']/descendant::span[@class='radio-input']")
	private WebElement paypalPaymentRadioButton;
	
	@FindBy(xpath="//iframe[@title='Secure card payment input frame']")
	private WebElement iframeElementForCardNumberTextField;
	
	@FindBy(xpath="//input[@name='cardnumber']")
	private WebElement cardNumberTextField;
	
	@FindBy(xpath="//button[text()='use this payment method']")
	private WebElement useThisPaymentMethodButton;
	
	
	public WebElement getCreditOrDebitPaymentCartRadioButton() {
		return creditOrDebitPaymentCartRadioButton;
	}

	public WebElement getPaypalPaymentRadioButton() {
		return paypalPaymentRadioButton;
	}

	public WebElement getIframeElementForCardNumberTextField() {
		return iframeElementForCardNumberTextField;
	}

	public WebElement getCardNumberTextField() {
		return cardNumberTextField;
	}

	public WebElement getUseThisPaymentMethodButton() {
		return useThisPaymentMethodButton;
	}
	
	
	
	
	
	
	
	

}
