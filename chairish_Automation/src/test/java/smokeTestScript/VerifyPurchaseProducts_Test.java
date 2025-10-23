package smokeTestScript;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import genericUtility.BaseClass;
import genericUtility.ListenerUtility;
import genericUtility.WebDriverUtility;
import objectRepository.HomePage;
import objectRepository.MyAccountPage;
@Listeners(genericUtility.ListenerUtility.class)
public class VerifyPurchaseProducts_Test extends BaseClass {
	@Test
	public void verifyPurchaseProductTest() {
		/*provide implicitly wait for page load*/
		WebDriverUtility wlib=new WebDriverUtility();
		wlib.waitForPageToLoad(driver);
		
		/*navigate to HomePage */
		HomePage hp=new HomePage(driver);
		
		/* click MyAccount Drop in homePage*/
		hp.getMyAccountDropDown().click();
		
		/* I want to go inside MyAccount dropDown*/
		MyAccountPage mp=new MyAccountPage(driver);
		wlib.useJavascriptExcecuterForClicktheElement(driver, mp.getPurchaseLink());
		//mp.getPurchaseLink().click();
		String url=driver.getCurrentUrl();
		
		/* verify excepted Result with the help of Assertion*/
		Assert.assertTrue(url.contains(".chairish.com/order"),"My Purchase Pages is not Displayed");
		Reporter.log("My Purchase Pages is Displayed",true);
		
		/* add Excepted result into report*/
		ListenerUtility.test.log(Status.INFO, "My Purchase Pages is Displayed");

}
}