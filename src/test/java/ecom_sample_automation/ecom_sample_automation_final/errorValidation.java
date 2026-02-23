package ecom_sample_automation.ecom_sample_automation_final;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import ecom_sample_automation.ecom_sample_automation_final_basetest.Retry;
import ecom_sample_automation.ecom_sample_automation_final_basetest.baseTest;

public class errorValidation extends baseTest {

	@Test(retryAnalyzer=Retry.class)

	public void loginErrorvalidation() throws IOException, InterruptedException {
			//Login Page
			login.loginaction("zoomtest@gmail.com", "India@112345");
			Assert.assertEquals("Incorrect email or password.", login.getEeeorMSG());
		}
	
	@Test

	public void eproductErrorValidation() throws IOException, InterruptedException {
			String ProductName = "ADIDAS ORIGINAL";
			//Login Page
			productPage product = login.loginaction("zoomtestt@gmail.com", "India@12345");
			//Product Page
			List <WebElement> ProductNames = product.productlist();
			product.addproducttocart(ProductName);
			cartPage cartPg = product.gotocartpage();
			//CretPage
			Boolean Match = cartPg.verifyProdectAdded("ADIDAS ORIGINALS");
			Assert.assertFalse(Match);
			
			
		}

}
