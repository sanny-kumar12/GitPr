package ecom_sample_automation.ecom_sample_automation_final_basetest;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import ecom_sample_automation.ecom_sample_automation_final.loginPage;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

public class baseTest {

	public WebDriver driver;
	public loginPage login;
	public WebDriver initlisebrowser() throws IOException {
		
		Properties pro = new Properties();
		FileInputStream file = new FileInputStream (System.getProperty("user.dir")+"\\src\\test\\java\\ecom_sample_automation\\ecom_sample_automation_final_propertyes\\GlobleData.properties");
		pro.load(file);
		String BrowserName = pro.getProperty("browser");
		 
		if(BrowserName.contains("chrome")) {
			ChromeOptions options = new ChromeOptions();
			if(BrowserName.contains("headlass")) {
			options.addArguments("headlass");
			}
		driver = new ChromeDriver(options);
		driver.manage().window().setSize(new Dimension(1440,900));
		
		
		}
	
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		
		return driver;
		
	}
	
	
	public List<HashMap<String, String>> getJsondataToMap(String filePath) throws IOException {
		//read json to String
		String JsonContain = FileUtils.readFileToString(new File(filePath),
				StandardCharsets.UTF_8);
		
		//String to hashMap using jackson databind
		
		ObjectMapper maper = new ObjectMapper ();
		List<HashMap<String,String>> data = maper.readValue(JsonContain, new TypeReference<List<HashMap<String,String>>>(){});
		return data;
		
	}
	
	public String getScreenshot(String testcasesName, WebDriver driver) throws IOException {
		
		TakesScreenshot TS = (TakesScreenshot)driver; // this is use to switch driver to screenshot mode
		File source = TS.getScreenshotAs(OutputType.FILE); // this is use to screenshot file type
		File file = new File(System.getProperty("user.dir")+ "//reportes" + testcasesName + ".png"); // this is the path of the screenshot is save
		FileUtils.copyFile(source, file); // this is copy the screen shot file
		return System.getProperty("user.dir")+ "//reportes" + testcasesName + ".png"; // this is return the file path
	}
	
	@BeforeMethod
	public loginPage launchApplication() throws IOException {
		
		driver = initlisebrowser();
		login = new loginPage (driver);
		login.GoTo();
		return login;
	}
	
	@AfterMethod
	public void tearDoen() {
		driver.close();
		
	}
	
	
	
}
