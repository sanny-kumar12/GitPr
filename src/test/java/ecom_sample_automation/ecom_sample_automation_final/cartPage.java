package ecom_sample_automation.ecom_sample_automation_final;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ecom_sample_automation.ecom_sample_automation_final_reusable.reusableThings;

public class cartPage extends reusableThings {
	WebDriver driver;
	
	public cartPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	

	@FindBy (xpath = "//div[@class = 'cartSection']/h3")
	List <WebElement> AddedProduct;
	@FindBy (xpath = "//li[@class='totalRow']/button")
	WebElement CheckOutButton;
	
	
	
	public Boolean verifyProdectAdded(String ProductName) {
		Boolean Match = AddedProduct.stream().anyMatch(Addprod-> Addprod.getText().equalsIgnoreCase(ProductName));
		return Match;
	}
	
	public checkOutPage checkoutbutton() {
		CheckOutButton.click();
		checkOutPage checkoutpage = new checkOutPage(driver);
		return checkoutpage;
	}

}
