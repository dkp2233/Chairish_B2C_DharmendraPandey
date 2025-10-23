package systemTestScript;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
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
import objectRepository.HomePage;

@Listeners(genericUtility.ListenerUtility.class)
public class VerifyFavoritesFunctionalityTest  extends BaseClass{
	@Test
	public void verifyFavoritesFunctionalityTest() throws EncryptedDocumentException, IOException, InterruptedException {
		
		/*use implicitly wait for load the page*/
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
		
		/*print productName which is fetched from excel*/
		Reporter.log(productName,true);
		
		/*click on favorite sign*/
		driver.findElement(By.xpath("//span[@class='js-product-favorite-count product-favorite-count']")).click();
		
		/*click on Chairish Icon and goto homePage */
		hp.getHomePageIcon().click();
		
		/*click on Favorite Link */
		hp.getFavoriteIconLink().click();
		
		hp.getFavoriteItem().click();
		
		/*give thread sleep for page loading*/
		Thread.sleep(3000);
		
		/*fetch the product title from favorite page and check */
		WebElement productTitleElement = driver.findElement(By.xpath("//div[@class='product-wrapper js-product-wrapper']/descendant::h3[contains(text(),'"+productName+"')]"));
		
		Thread.sleep(3000);
		/*using javascriptExecuter click on element*/
		wlib.useJavascriptExcecuterForScrollIntoView(driver, productTitleElement);
		
		/*then fetch text*/
		String prpductTitle = productTitleElement.getText();
		
		/*verify expected result by assertion */
		Assert.assertTrue(prpductTitle.contains(productName),"selected Element is not Present in Favorite Page");
		Reporter.log("selected Element is Present in Favorite Page",true);
		ListenerUtility.test.log(Status.INFO, "selected Element is Present in Favorite Page");
		
		
		
		
		
		
	}

}
