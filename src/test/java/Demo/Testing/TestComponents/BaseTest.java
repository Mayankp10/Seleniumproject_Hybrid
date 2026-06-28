package Demo.Testing.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;
import io.github.bonigarcia.wdm.WebDriverManager;
import io.github.bonigarcia.wdm.webdriver.WebDriverBrowser;
import io.github.bonigarcia.wdm.WebDriverManager;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import Demo.pageobjects.LandingPage;

public class BaseTest {
	
	   public WebDriver driver;
	   public LandingPage page;
	
	public WebDriver initialzeDriver() throws IOException {
		
		
		Properties prop = new Properties();
		
		FileInputStream fis = new  FileInputStream("C:\\Users\\Nilesh\\eclipse-workspace\\Testing\\src\\main\\java\\Demo\\Resources\\GlobalData.properties");
		prop.load(fis);
		String browserName =System.getProperty("browser") !=null ? System.getProperty("browser") : prop.getProperty("browser");
		// prop.getProperty("browser");
		System.out.println("Browser from properties: " + browserName);

		
		if (browserName.contains("chrome"))
		{
			ChromeOptions options = new ChromeOptions();  // Used for headless execution of program in jenkins.
			WebDriverManager.chromedriver().setup();
			if(browserName.contains("headless")) {
			options.addArguments("headless");
			}
			 driver = new ChromeDriver(options);
			 driver.manage().window().setSize(new Dimension(1440,900)); // full screen

		
		}
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		return driver;
	}
		
		public List<HashMap<String,String>> getJsonDataToMap(String Filepath) throws IOException {
			
			// reading Json to String
			String JsonContent = FileUtils.readFileToString(new File(Filepath),
					StandardCharsets.UTF_8);
			
			// String to HashMap
			
			ObjectMapper mapper = new ObjectMapper(); 
			List<HashMap<String,String>> data = mapper.readValue(JsonContent, new TypeReference<List<HashMap<String,String>>>(){});
			return data;
		
	}
	@BeforeMethod(alwaysRun=true)
	public LandingPage launchApplication() throws IOException {
		
		driver = initialzeDriver();
		 page = new LandingPage(driver);
		page.goTo();
		return page;
	}
	
	@AfterMethod(alwaysRun=true)
	public void tearDown() {
		driver.close();
	}
	
	public String getScreenshot(String testCaseName, WebDriver driver) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File file = new File("C:\\Users\\Nilesh\\eclipse-workspace\\Testing"+ "//reports//"+testCaseName+".png");
		FileUtils.copyFile(source, file);
		return "C:\\Users\\Nilesh\\eclipse-workspace\\Testing"+ "//reports//"+testCaseName+".png";
		
		
	}

}
