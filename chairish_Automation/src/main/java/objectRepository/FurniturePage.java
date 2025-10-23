package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FurniturePage {
	WebDriver driver;
	public FurniturePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	@FindBy(xpath="//nav[@id='js-product-nav']/descendant::span[contains(text(),'Furniture')]")
	private WebElement furnitureLink;
	
	@FindBy(xpath="//span[text()='New Arrivals']/..//span[@class='cicon cicon-checkmark-fill js-cicon']")
	private WebElement filterNewArrivels;
	
	@FindBy(xpath="//div[@class='js-facet-choice-group facet-choice-group']/descendant::span[text()='Seating']/..//span[@class='cicon cicon-checkmark-fill js-cicon']")
	private WebElement filterCategorySeating;
	
	@FindBy(xpath="//span[text()='Accent Chairs']/preceding-sibling::span")
	private WebElement filterAccentChair;
	
	@FindBy(xpath="//span[text()='Vintage, Antique, or Pre-owned']/preceding-sibling::span")
	private WebElement filterItemTypeVintage;
	
	@FindBy(xpath="//span[text()='Under $800']/preceding-sibling::span")
	private WebElement filterItemTypePrice;
	public WebElement getFurnitureLink() {
		return furnitureLink;
	}

	public WebElement getFilterNewArrivels() {
		return filterNewArrivels;
	}

	public WebElement getFilterCategorySeating() {
		return filterCategorySeating;
	}

	public WebElement getFilterAccentChair() {
		return filterAccentChair;
	}

	public WebElement getFilterItemTypeVintage() {
		return filterItemTypeVintage;
	}

	public WebElement getFilterItemTypePrice() {
		return filterItemTypePrice;
	}
	
	

}
