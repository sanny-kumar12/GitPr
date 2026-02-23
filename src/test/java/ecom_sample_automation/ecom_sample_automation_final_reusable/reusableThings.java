package ecom_sample_automation.ecom_sample_automation_final_reusable;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import ecom_sample_automation.ecom_sample_automation_final.cartPage;
import ecom_sample_automation.ecom_sample_automation_final.orderpage;

public class reusableThings {

	WebDriver driver;
	public reusableThings(WebDriver driver) {
		this.driver=driver;
	}
	
	@FindBy (xpath = "//button[contains(@routerlink,'cart')]")
	WebElement CartButtob;
	
	@FindBy (xpath = "//button[contains(@routerlink,'myorders')]")
	WebElement MyOddersButtob;
	public void reusable(By FindBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(FindBy));
		
	}
	
	public cartPage gotocartpage() throws InterruptedException {
		sleep();
		CartButtob.click();
		cartPage cartPg = new cartPage(driver);
		return cartPg;
	}
	
	public orderpage gotoOrderpage() throws InterruptedException {
		sleep();
		MyOddersButtob.click();
		orderpage orderPg = new orderpage(driver);
		return orderPg;
	}
	
	public void sleep() throws InterruptedException {
		Thread.sleep(1000);
	}
	
}
