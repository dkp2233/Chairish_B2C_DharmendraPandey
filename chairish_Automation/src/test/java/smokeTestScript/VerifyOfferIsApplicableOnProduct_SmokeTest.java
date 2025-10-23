package smokeTestScript;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import genericUtility.BaseClass;
import genericUtility.ExcelUtility;
import genericUtility.ListenerUtility;
import genericUtility.WebDriverUtility;
import objectRepository.HomePage;
import objectRepository.ProductPage;

@Listeners(genericUtility.ListenerUtility.class)
public class VerifyOfferIsApplicableOnProduct_SmokeTest extends BaseClass{
@Test
public void verifyOfferIsApplicableOnProducts_Test() throws EncryptedDocumentException, IOException {
	/*provide implicitly wait */
	WebDriverUtility wlib=new WebDriverUtility();
	wlib.waitForPageToLoad(driver);
	
	/*fetch the data from excel file */
	ExcelUtility elib=new ExcelUtility();
	String productCategory = elib.getDataFromExcelFile("Product", 1, 0);
	String productName = elib.getDataFromExcelFile("Product", 1, 1);
	
	/*goto HamePage search element in searchTestFileld*/
	HomePage hp=new HomePage(driver);
	hp.getSearchTextField().sendKeys(productCategory,Keys.ENTER);
	
	/*choose any similar product and add to cart*/
	driver.findElement(By.xpath("//a[contains(@href,'/collection/"+productCategory+"/new')]")).click();
	
	/* write Dynamic xpath for particular item */
	driver.findElement(By.xpath("//img[contains(@alt,'"+productName+"')]")).click();
	
	/*goto product and click make an offer*/
	ProductPage pp=new ProductPage(driver);
	pp.getMakeAnOfferLink().click();
	
	/*choose any offer*/
	driver.findElement(By.xpath("//div[@class='offer-border border-color-1']")).click();
	
	/*click into review offer*/
	pp.getReviewOfferButton().click();
	String title=driver.getTitle();
	
	System.out.println(title);
	//verify the expected result
	Assert.assertTrue(title.contains("Offer"),"offer is Not Applied");
	Reporter.log("offer is Applied",true);
	ListenerUtility.test.log(Status.INFO, "offer is Applied");
    hp.getHomePageIcon().click();
    
	
}
}
