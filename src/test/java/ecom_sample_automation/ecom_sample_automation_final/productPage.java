package ecom_sample_automation.ecom_sample_automation_final;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ecom_sample_automation.ecom_sample_automation_final_reusable.reusableThings;

public class productPage extends reusableThings {
	WebDriver driver;
	
	public productPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy (css = ".mb-3")
	List <WebElement> Products;
	By FilterProduct = By.cssSelector(".mb-3");
	By AddTocart = By.xpath(".//button[contains(@class,'btn w-10 rounded')]");

	
	public List<WebElement> productlist() {
		reusable(FilterProduct);
		return Products;
	}
	
	public WebElement getproductbyname(String ProductName) {
		WebElement products = productlist().stream().filter(Product -> Product.findElement(By.cssSelector("b")).getText().equalsIgnoreCase(ProductName)).findFirst().orElse(null);
		return products;
	}

	public void addproducttocart(String ProductName) {
		WebElement products = getproductbyname (ProductName);
		products.findElement(AddTocart).click();
	}
}
