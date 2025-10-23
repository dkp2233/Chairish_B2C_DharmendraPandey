package systemTestScript;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import genericUtility.BaseClass;
import genericUtility.ListenerUtility;
import genericUtility.WebDriverUtility;
import objectRepository.FurniturePage;
@Listeners(genericUtility.ListenerUtility.class)
public class VerifyTheFilterTest extends BaseClass {
	@Test
	public void verifyFilterInProductTest() throws InterruptedException {
		/*give implicitly wait for page Load*/
		WebDriverUtility wlib=new WebDriverUtility();
		wlib.waitForPageToLoad(driver);
		
		/*click into Furniture link*/
		FurniturePage fp=new FurniturePage(driver);
		fp.getFurnitureLink().click();
		
		/*close Invitation Popup but this popup some time come only */
		//driver.findElement(By.xpath("//div[@id='js-chairish-email-modal']/descendant::span")).click();
	
		
		/*goto category option click into new arrivals products*/
		fp.getFilterNewArrivels().click();
		
		/*using javacscriptExecutor scroll the window and click into product and choose seating category*/
		//fp.getFilterCategorySeating();
		wlib.useJavascriptExcecuterForClicktheElement(driver, fp.getFilterCategorySeating());
		
		/*using javascriptExecuter select sub category   AccentChair*/
		wlib.useJavascriptExcecuterForClicktheElement(driver, fp.getFilterAccentChair());
		
		/*using javascriptExecuter select item type */
		wlib.useJavascriptExcecuterForClicktheElement(driver, fp.getFilterItemTypeVintage());;
		
		/*using javascriptExecuter select Price under $800*/
		wlib.useJavascriptExcecuterForClicktheElement(driver, fp.getFilterItemTypePrice());
		
		/*give thread sleep for wait for apply all filter then capture product price*/
		Thread.sleep(3000);
		
		/*select any product price and click it */

		// Capture the price of product
		String productPrice = driver.findElement(By.xpath("//h3[@class='product-title']"
				+ "/following-sibling::div[@class='your-price listed_reduced']"
				+ "/span/strong[contains(text(),'$')]")).getText();
		
		/*using reporter.log print product price into console*/
		Reporter.log(productPrice,true);

		// Remove $ symbol and other non-digit characters (like commas)
		productPrice = productPrice.replaceAll("[^0-9]", "");
		
		// Convert fetched product price string to integer
		int intProductPrice = Integer.parseInt(productPrice);

		// Using assertion to verify that price is below 800
		Assert.assertTrue(intProductPrice < 800, "Product price is not below $800! Actual price: " + intProductPrice);
		Reporter.log("Product price is not below $800! Actual price: \" + intProductPrice",true);
		
		ListenerUtility.test.log(Status.INFO, "Product price is  below $800! Actual price: \\\" + intProductPrice");
		
		
	}

}
