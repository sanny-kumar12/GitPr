package ecom_sample_automation.ecom_sample_automation_final;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import ecom_sample_automation.ecom_sample_automation_final_basetest.baseTest;

public class endToEnd extends baseTest {
	String ProductName = "ADIDAS ORIGINAL";
	String CountryName = "India";
@Test(dataProvider = "getData", groups = {"makeorder"})

public void enetoend(HashMap<String,String>input) throws IOException, InterruptedException {
		//Login Page
		productPage product = login.loginaction(input.get("email"), input.get("Password"));
		//Product Page
		List <WebElement> ProductNames = product.productlist();
		product.addproducttocart(input.get("product"));
		cartPage cartPg = product.gotocartpage();
		//CretPage
		Boolean Match = cartPg.verifyProdectAdded(input.get("product"));
		Assert.assertTrue(Match);
		checkOutPage address = cartPg.checkoutbutton();
		//AddersspPage
		address.countrySelect(CountryName);
		confirmationPage confirmMSG = address.submitOrder();
		//ConfirmPage
		String confirmMS = confirmMSG.getMessage();
		Assert.assertEquals(confirmMS, "THANKYOU FOR THE ORDER.");
		confirmMSG.invoice();
	}

@Test (dependsOnMethods = {"enetoend"})

public void Odderhistory() throws InterruptedException {
	
	productPage product = login.loginaction("zoomtestt@gmail.com", "India@12345");
	orderpage orderPg = product.gotoOrderpage();
	Assert.assertTrue(orderPg.verifyOrderProduct(ProductName));
}

@DataProvider
public Object[][] getData() throws IOException{
	
	List<HashMap<String,String>> data = getJsondataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\ecom_sample_automation\\ecom_sample_automation_final_Data\\makeorder.json");
	
	return new Object [][] { {data.get(0)}, {data.get(1)} };
	
}




}
