package objectRepository;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;


public class LoginPage {
WebDriver driver;
public LoginPage(WebDriver driver) {
this.driver=driver;
PageFactory.initElements(driver, this);
}

@FindBy(xpath = "//input[@id='id_email']")
private WebElement userNameTextField;

@FindBy(xpath = "//input[@id='id_password']")
private WebElement passwordTextField;

@FindBy(xpath = "//button[text()='Sign In']")
private WebElement signInButton;

public WebElement getUserNameTextField() {
	return userNameTextField;
}

public WebElement getPasswordTextField() {
	return passwordTextField;
}

public WebElement getSignInButton() {
	return signInButton;
}



public void loginToChairish(String userName,String password) throws InterruptedException {
	WelcomePage wl=new WelcomePage(driver);
	wl.gotoLogin();
	userNameTextField.sendKeys(userName);
	passwordTextField.sendKeys(password);
	signInButton.click();
	Thread.sleep(4000);
	Reporter.log("Login Successfuly",true);
	
}
}
