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
public class VerifyUserAbleTOCheckFavoritesIteam_Test extends BaseClass {
	@Test
	public void verifyUserCanAbleToSeeFavoritesItem_test() {
		/*provide implicitly wait */
		WebDriverUtility wlib=new WebDriverUtility();
		wlib.waitForPageToLoad(driver);
		
		/*create object of homePage navigate to my account drop down*/
		HomePage hp=new HomePage(driver);

		hp.getMyAccountDropDown().click();
		
		MyAccountPage mp=new MyAccountPage(driver);
		
		//mp.getFavoriteLink().click();
		wlib.useJavascriptExcecuterForClicktheElement(driver, mp.getFavoriteLink());
		
		
		String url=driver.getCurrentUrl();
		Assert.assertTrue(url.contains("favorite"),"favorites item is not Displayed");
		Reporter.log("Favorites item is Displayed",true);
		ListenerUtility.test.log(Status.INFO, "Favorites item is Displayed");
	}
	

}
