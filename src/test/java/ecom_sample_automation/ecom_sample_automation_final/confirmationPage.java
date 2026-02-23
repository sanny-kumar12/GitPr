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

	public class confirmationPage extends reusableThings {
		WebDriver driver;
		
		public confirmationPage(WebDriver driver) {
			super(driver);
			this.driver = driver;
			PageFactory.initElements(driver, this);
		}
		
		
		@FindBy (css = ".hero-primary")
		WebElement confirmMSG;
		
		@FindBy (css = ".btn-primary")
		WebElement InvoiceDownloade;
		
		public String getMessage() {
			return confirmMSG.getText();
		}
		
		public void invoice() throws InterruptedException {
			sleep();
			InvoiceDownloade.click();
		}
}
