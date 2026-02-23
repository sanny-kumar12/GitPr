package ecom_sample_automation.ecom_sample_automation_final;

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

public class endToEnd {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		String ProductName = "ADIDAS ORIGINAL";
		String CountryName = "India";
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
		//Login Page 
		loginPage login = new loginPage (driver);
		
		driver.findElement(By.id("userEmail")).sendKeys("zoomtestt@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("India@12345");
		driver.findElement(By.id("login")).click();
		//Product Page
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		List <WebElement> ProductNames =  driver.findElements(By.cssSelector(".mb-3"));
		
		WebElement products = ProductNames.stream().filter(Product -> Product.findElement(By.cssSelector("b")).getText().equalsIgnoreCase(ProductName)).findFirst().orElse(null);
		products.findElement(By.xpath(".//button[contains(@class,'btn w-10 rounded')]")).click();
		WebDriverWait waits = new WebDriverWait(driver, Duration.ofSeconds(5));

		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[contains(@routerlink,'cart')]")).click();
		//CretPage
		List <WebElement> AddedProduct =  driver.findElements(By.xpath("//div[@class = 'cartSection']/h3"));
		Boolean Match = AddedProduct.stream().anyMatch(Addprod-> Addprod.getText().equalsIgnoreCase(ProductName));
		Assert.assertTrue(Match);
		driver.findElement(By.xpath("//li[@class='totalRow']/button")).click();
		//AddersspPage
		//driver.findElement(By.xpath("//input[contains(@placeholder,'Country')]")).click();
		Actions act = new Actions(driver);
		act.sendKeys(driver.findElement(By.xpath("//input[contains(@placeholder,'Country')]")), CountryName).build().perform();
		waits.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".list-group")));
		//.list-group-item:nth-last-of-type(2)
		driver.findElement(By.xpath("//button[contains(@class,'ta-item')][2]")).click();
		driver.findElement(By.cssSelector(".action__submit ")).click();
		String confirmMSG = driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertEquals(confirmMSG, "THANKYOU FOR THE ORDER.");
		Thread.sleep(1000);
		driver.findElement(By.cssSelector(".btn-primary")).click();
		
		
		
	
	}

}
