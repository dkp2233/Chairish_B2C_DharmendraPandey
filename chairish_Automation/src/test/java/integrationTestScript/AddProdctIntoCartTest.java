package integrationTestScript;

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
import objectRepository.ProductPage;
@Listeners(genericUtility.ListenerUtility.class)
public class AddProdctIntoCartTest extends BaseClass {
	@Test
	public void verifyAddProductInCart_Test() throws EncryptedDocumentException, IOException, InterruptedException {
		/*fetch the product name from excel file*/
		ExcelUtility eLib=new ExcelUtility();
		WebDriverUtility wlib=new WebDriverUtility();
		String productCategory=eLib.getDataFromExcelFile("product", 1, 0);
		
		/* goto homePage and enter productCategory into searchTextField*/
		HomePage hp=new HomePage(driver);
		hp.getSearchTextField().sendKeys(productCategory,Keys.ENTER);
		
		/*choose any similar product and add to cart using javascriptexecuter*/
		WebElement similarProductEle = driver.findElement(By.xpath("//a[contains(@href,'/collection/"+productCategory+"/new')]"));
		wlib.useJavascriptExcecuterForClicktheElement(driver, similarProductEle);
		
		/*choose particular productName from excel*/
		String productName = eLib.getDataFromExcelFile("Product", 1, 1);
		driver.findElement(By.xpath("//img[contains(@alt,'"+productName+"')]")).click();
		
		/*Add product into cart*/
		ProductPage pp=new ProductPage(driver);
		pp.getAddToCartLink().click();
		
		/*click into checkOut*/
		
		//Thread.sleep(4000);
		wlib.waitForPageToLoad(driver);
		pp.getCheckOutLink().click();
		
		/*Click Chairish Icon and goto hamePage */
		hp.getHomePageIcon().click();
		
		/*go to cart Icon */
		hp.getCartIconLink().click();
		
		/*write the xpath for element and fetch the text* //a[@class='cart-item-title'] */
	     wlib.waitForelementToBeClickable(driver, driver.findElement(By.xpath("//a[text()='Dixon Bed in Grey in Queen']")));
		String cartItemName = driver.findElement(By.xpath("//a[text()='Dixon Bed in Grey in Queen']")).getText();

		System.out.println(cartItemName);
		/* close my cart Page*/
		driver.findElement(By.xpath("//span[@class='cicon cicon-close-stroke']")).click();
		
		/*verify the excepted result with assertion*/
		System.out.println(cartItemName);
		Assert.assertTrue(cartItemName.contains(productName),"Product is not added to the cart");
		Reporter.log("Product is added to the cart",true);
		ListenerUtility.test.log(Status.PASS, "Product is added to the cart");
		Thread.sleep(2000);
		
	}

}
