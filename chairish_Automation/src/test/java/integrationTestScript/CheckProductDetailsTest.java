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

@Listeners(genericUtility.ListenerUtility.class)
public class CheckProductDetailsTest extends BaseClass {
	@Test
	public void checkProductDetailsTest() throws EncryptedDocumentException, IOException {
		/*use implicitly wait for load element into WebPage*/
		WebDriverUtility wlib=new WebDriverUtility();
		wlib.waitForPageToLoad(driver);
		
		/*fetch the Product name from excelFile*/
		ExcelUtility elib=new ExcelUtility();
		String productCategory=elib.getDataFromExcelFile("Product", 1, 0);
		String productName = elib.getDataFromExcelFile("Product", 1, 1);
		
		/*Goto HomePage and Search Product category into search box*/
		HomePage hp=new HomePage(driver);
		hp.getSearchTextField().sendKeys(productCategory,Keys.ENTER);
		
		/*page navigate to  matching category*/
		/*click on one Particular Product and writing Dynamic xpath */
		driver.findElement(By.xpath("//a[contains(@href,'/collection/"+productCategory+"/new')]")).click();
		
		 	
		/*page navigate to matching product*/
		driver.findElement(By.xpath("//img[contains(@alt,'"+productName+" in Grey')]")).click();
		
		/*capture all product details and write into excel sheet*/
		String productTitle = driver.findElement(By.xpath("//h1[@class='product-title']")).getText();
		
		String productPrice = driver.findElement(By.xpath("//strong[@class='product-price-value']")).getText();
		
		String clientDetails = driver.findElement(By.xpath("//div[@class='seller-info-details']")).getText();
		
		/*write those details into excel sheet */
		elib.setDataIntoExcel("Product", 1, 3, productTitle);
		
		elib.setDataIntoExcel("Product", 1, 4, productPrice);
		
		elib.setDataIntoExcel("Product", 1, 5, clientDetails);
		
		/*verify using assertion */
		Assert.assertTrue(productTitle.contains(productName),"Product is not available");
		Reporter.log("Product is availble",true);
		ListenerUtility.test.log(Status.PASS, "Product is added to the cart");
		
		/*goto home page */
		hp.getHomePageIcon().click();
		
		
		
		
		
		
		
	   	
		
	}

}
