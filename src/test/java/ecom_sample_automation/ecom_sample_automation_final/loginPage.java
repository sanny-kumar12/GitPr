package ecom_sample_automation.ecom_sample_automation_final;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ecom_sample_automation.ecom_sample_automation_final_reusable.reusableThings;

public class loginPage extends reusableThings{
	WebDriver driver;
	
	public loginPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy (id = "userEmail")
	WebElement UserID;
	
	@FindBy (id = "userPassword")
	WebElement UserPassword;
	
	@FindBy (id = "login")
	WebElement SubmitButton;
	
	@FindBy (css = "[class*='flyInOut']")
	WebElement ErrorMSG;
	
	//.ng-tns-c4-3.ng-star-inserted.ng-trigger.ng-trigger-flyInOut.ngx-toastr.toast-error
	
	public productPage loginaction(String user, String pass){
		UserID.sendKeys(user);
		UserPassword.sendKeys(pass);
		SubmitButton.click();
		productPage product = new productPage(driver);
		return product;
	}

	public String getEeeorMSG() throws InterruptedException {
		sleep();
		return ErrorMSG.getText();
	}
	
	public void GoTo() {
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	}

	
	
}
