package ecom_sample_automation.ecom_sample_automation_final;

import org.openqa.selenium.WebDriver;
	import java.util.List;
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import ecom_sample_automation.ecom_sample_automation_final_reusable.reusableThings;

	public class checkOutPage extends reusableThings {
		WebDriver driver;
		
		public checkOutPage(WebDriver driver) {
			super(driver);
			this.driver = driver;
			PageFactory.initElements(driver, this);
		}
		
		
		@FindBy (css = ".action__submit ")
		WebElement SubmitButton;
		
	@FindBy (xpath = "//input[contains(@placeholder,'Country')]")
	WebElement countryNmaeselection;
	
	
	@FindBy (xpath = "//button[contains(@class,'ta-item')][2]")
	WebElement countryselection;
	
	By waitfor = By.cssSelector(".list-group");
	
	public void countrySelect(String CountryName) {
		
		Actions act = new Actions(driver);
		act.sendKeys(driver.findElement(By.xpath("//input[contains(@placeholder,'Country')]")), CountryName).build().perform();
		reusable(By.cssSelector(".list-group"));
		countryselection.click();
	}
	
	public confirmationPage submitOrder() {
		SubmitButton.click();
		return new confirmationPage(driver);
	}
	

}
