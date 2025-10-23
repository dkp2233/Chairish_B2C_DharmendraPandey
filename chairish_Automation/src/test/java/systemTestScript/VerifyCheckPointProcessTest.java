package systemTestScript;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import genericUtility.BaseClass;
import genericUtility.ExcelUtility;
import genericUtility.ListenerUtility;
import genericUtility.WebDriverUtility;
import objectRepository.CheckOutPage;
import objectRepository.HomePage;
import objectRepository.MyCartPage;
import objectRepository.ProductPage;

@Listeners(genericUtility.ListenerUtility.class)
public class VerifyCheckPointProcessTest extends BaseClass {
	@Test
	public void verifyCheckPointProcessTest() throws EncryptedDocumentException, IOException, InterruptedException {
		WebDriverUtility wlib=new WebDriverUtility();
		wlib.waitForPageToLoad(driver);
		
		/*
		 * write beds into search text field and choose one suggestion from suggestion
		 * options
		 */
		/* fetch the product name from excel file and avoid hard coding */
		ExcelUtility elib = new ExcelUtility();
		String productName = elib.getDataFromExcelFile("Product", 1, 0);

		/* enter product name into search text field */
		HomePage hp = new HomePage(driver);
		hp.getSearchTextField().sendKeys(productName);

		/* select one option from suggestions using webDriverWait  */
		WebElement suggestionElement = driver.findElement(By.xpath("//ul[@class='menu-suggestion-list js-menu-suggestion-list']"
				+ "/descendant::strong[text()='Bedroom Bedframes']"));
		wlib.waitForelementToBeClickable(driver, suggestionElement);
		suggestionElement.click();
		
		/*close register adv..*/
	//	String xpathForAdvWindow = "//div[@id='js-chairish-email-modal']/descendant::span";
		
		//wlib.waitForvisibilityOfElementLocated(driver, xpathForAdvWindow);
		
		
		/*select one product  product*/
		driver.findElement(By.xpath("//div[@class='product-wrapper js-product-wrapper']/descendant::img[@alt='Rustic Oak Queen Bed - Dark For Sale']")).click();
		
		/*add product into cart*/
		ProductPage pp=new ProductPage(driver);
		pp.getAddToCartLink().click();
		
		/*goto home page and click on my cart */
		hp.getHomePageIcon().click();
		
		hp.getCartIconLink().click();
		
		/*click into checkout button*/
		MyCartPage mp=new MyCartPage(driver);
		mp.getMyCheckOut().click();
		
		/*fetch customer address from excel and enter into ShippingAdress*/
		String customerName = elib.getDataFromExcelFile("ShippingAddress", 1, 0);
		String streetAddress = elib.getDataFromExcelFile("ShippingAddress", 1, 1);
		String cityName = elib.getDataFromExcelFile("ShippingAddress", 1, 2);
		String postalCode = elib.getDataFromExcelFile("ShippingAddress", 1, 3);
		String phonenumber = elib.getDataFromExcelFile("ShippingAddress", 1, 4);
		String countryName = elib.getDataFromExcelFile("ShippingAddress", 1, 5);
		String statesName = elib.getDataFromExcelFile("ShippingAddress", 1, 6);
		
		/*enter all details into chechOut Page*/
		CheckOutPage cp=new CheckOutPage(driver);
		
		/*enter customer name */
		cp.getNameTextField().sendKeys(customerName);
		
		/*goto country dropDown*/
		cp.getCountryDropDown().click();
		wlib.selectDataDropDownByVisibleText(cp.getCountryDropDown(), countryName);
		
		/*enter street address */
		cp.getStreetAdressLine().sendKeys(streetAddress);
		
		/*scroll upto city name*/
		wlib.useJavascriptExcecuterForScrollIntoView(driver, cp.getCityName());
		wlib.useJavascriptExcecuterforSendDatatoElement(driver, cp.getCityName(), cityName);
		/*enter city name*/
		
		/*select states from drop down*/
		cp.getStateDrapDown().click();
		wlib.selectDataDropDownByVisibleText(cp.getStateDrapDown(), statesName);
		
		/*enter postal code */
		cp.getPostalCode().sendKeys(postalCode);
		
		/*enter phone number*/
		cp.getPhoneNumberTextField().sendKeys(phonenumber);
		
		/*enter use this address*/
		cp.getUseThisAddressButton().click();
		
	
		/*verify the expected result with the help of assertion */
	
		String currentUrl = driver.getCurrentUrl();
		Assert.assertTrue(currentUrl.contains("cart"),"checkOutProcess is not pass");
		Reporter.log("checkOutProcess is  pass",true);
		ListenerUtility.test.log(Status.INFO, "checkOutProcess is  pass");
			
	}

}
