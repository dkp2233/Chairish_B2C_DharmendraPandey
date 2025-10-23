package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckOutPage {
	WebDriver driver;
	public CheckOutPage(WebDriver driver ) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//section[@id='js-card-shipping-address']/descendant::input[@name='name']")
	private WebElement nameTextField;
	
	
	@FindBy(xpath="//section[@id='js-card-shipping-address']/descendant::input[@name='street_address_line_1']")
	private WebElement streetAdressLine;
	
	@FindBy(xpath="//section[@id='js-card-shipping-address']/descendant::input[@id='id_city']")
	private WebElement citytextField;
	
	@FindBy(xpath="//section[@id='js-card-shipping-address']/descendant::input[@id='id_postal_code']")
	private WebElement postalCode;
	
	@FindBy(xpath="//section[@id='js-card-shipping-address']/descendant::input[@id='id_phone_number']")
	private WebElement phoneNumberTextField;
	
	@FindBy(xpath="//button[text()='use this address']")
	private WebElement useThisAddressButton;
	
	@FindBy(xpath="//span[text()='Free Local Pickup']/ancestor::div[@class='js-shipping-option shipping-option']/descendant::span/input")
	private WebElement freelocalPickupRadioButton;
	
	@FindBy(xpath="//div[@class='js-payment-method-stripe payment-method-stripe payment-method']/descendant::span[@class='radio-input']")
	private WebElement creditOrDebitCartRadioButton;
	
	
	@FindBy(xpath="//select[@id='id_country_code']")
	private WebElement countryDropDown;
	
	@FindBy(xpath="//option[contains(text(),'United States')]")
	private WebElement countryname;
	
	@FindBy(xpath="//select[@name='state']")
	private WebElement stateDrapDown;
	
	@FindBy(xpath="//select[@name='state']/option[contains(text(),'CA - California')]")
	private WebElement cityName;
	
	
	
	
	public WebElement getCreditOrDebitCartRadioButton() {
		return creditOrDebitCartRadioButton;
	}

	public WebElement getCountryDropDown() {
		return countryDropDown;
	}

	public WebElement getCountryname() {
		return countryname;
	}

	public WebElement getStateDrapDown() {
		return stateDrapDown;
	}

	public WebElement getCityName() {
		return cityName;
	}

	public WebElement getFreelocalPickupRadioButton() {
		return freelocalPickupRadioButton;
	}

	public WebElement getNameTextField() {
		return nameTextField;
	}

	public WebElement getStreetAdressLine() {
		return streetAdressLine;
	}

	public WebElement getCitytextField() {
		return citytextField;
	}

	public WebElement getPostalCode() {
		return postalCode;
	}

	public WebElement getPhoneNumberTextField() {
		return phoneNumberTextField;
	}

	public WebElement getUseThisAddressButton() {
		return useThisAddressButton;
	}
	
	
	
	
	
}
