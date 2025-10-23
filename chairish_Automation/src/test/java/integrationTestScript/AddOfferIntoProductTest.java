package integrationTestScript;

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
public class AddOfferIntoProductTest extends BaseClass{
	@Test
	public void addOfferIntoProductTest() throws EncryptedDocumentException, IOException {
		
		/*provide implicitly wait for load the element in webPage*/
		WebDriverUtility wlib=new WebDriverUtility();
		wlib.waitForPageToLoad(driver);
		
		/*fetch product category and product name from excel*/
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
		
		/*using javascriptExecutor click on makeOn offer link*/
		wlib.useJavascriptExcecuterForClicktheElement(driver, pp.getMakeAnOfferLink());
		//pp.getMakeAnOfferLink().click();
		
		/*choose any offer*/
		driver.findElement(By.xpath("//div[@class='offer-border border-color-1']")).click();
		
		/*click into review offer*/
		pp.getReviewOfferButton().click();
		
		/*verify the expected result using assertion*/
		String offer = driver.findElement(By.xpath("(//div[@class='receipt-line-item']/descendant::div[contains(text(),'Your offer')])[position()=2]")).getText();
		System.out.println(offer);
		String getOffer = elib.getDataFromExcelFile("Product", 1, 2);
		Assert.assertTrue(offer.contains(getOffer),"user not able to add offer in product");
		Reporter.log("user successfuly add offer into product",true);
		ListenerUtility.test.log(Status.PASS, "user successfuly add offer into product");
		
		/*navigate to homePage*/
		hp.getHomePageIcon().click();
	}
	

}
