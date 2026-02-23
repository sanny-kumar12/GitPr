package ecom_sample_automation.ecom_sample_automation_final;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ecom_sample_automation.ecom_sample_automation_final_reusable.reusableThings;

public class orderpage extends reusableThings {
	WebDriver driver;
	
	public orderpage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	

	@FindBy (xpath = "//tr[@class='ng-star-inserted']/td[2]")
	List <WebElement> Orderedproduct;
	@FindBy (xpath = "//li[@class='totalRow']/button")
	WebElement CheckOutButton;
	
	
	
	public Boolean verifyOrderProduct(String ProductName) {
		Boolean Match = Orderedproduct.stream().anyMatch(Addprod-> Addprod.getText().equalsIgnoreCase(ProductName));
		return Match;
	}
		

}
