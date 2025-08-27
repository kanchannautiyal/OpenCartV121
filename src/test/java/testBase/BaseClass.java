package testBase;


import java.net.URL;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;

//import org.apache.logging.log4j.core.Logger;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.apache.logging.log4j.LogManager;  //Log4j
import org.apache.logging.log4j.Logger;  //Log4j

public class BaseClass {
	
	static public WebDriver driver;
	public Logger logger;
	public Properties p;
	
	
	
	@BeforeClass(groups= {"sanity","regression","master","datadriven"})
	@Parameters({"os","browser"})
	public void Setup(String os,String br) throws IOException {
		
		
		FileReader file = new FileReader("./src//test//resources//config.properties");
		p= new Properties();
		p.load(file);
		logger = LogManager.getLogger(this.getClass());
		
		//FOR SELENIUM GRID REMOTE EXECUTION
		
		if(p.getProperty("execution_env").equalsIgnoreCase("remote")) {
			DesiredCapabilities capabilities = new DesiredCapabilities();
			
			if(os.equalsIgnoreCase("windows")) {
				capabilities.setPlatform(Platform.WIN10);
			}
			else if(os.equalsIgnoreCase("MAC")){
				capabilities.setPlatform(Platform.MAC);
			}
			else {
				System.out.println("No Matching Os");
				return;
			}
		
		
		switch(br.toLowerCase()) {
		case "chrome": capabilities.setBrowserName("chrome"); break;
		case "firefox": capabilities.setBrowserName("firefox"); break;
	    default: System.out.println("No Matching Browser");return;
		}	
		
		driver = new RemoteWebDriver(new URL("http://192.168.1.5:4444/wd/hub"),capabilities);
		
			
		}
		
		 
		// FOR LOCAL EXECUTION 
		
		if(p.getProperty("execution_env").equalsIgnoreCase("local")) {
		
		System.setProperty("webdriver.edge.driver", "C:\\Users\\user\\Downloads\\edgedriver_win64\\msedgedriver.exe");
		switch(br.toLowerCase()) {
		case "chrome": driver=new ChromeDriver();break;
        case "firefox" : driver = new FirefoxDriver();break;
        case "edge" : driver = new EdgeDriver(); break;
		default: System.out.print("Invalid browser name");return;
		
		}
		
		}
		
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(p.getProperty("APPUrl")); //reading value from prop file .to remove hard coded values
		driver.manage().window().maximize();
	
		
	}
	
	@AfterClass(groups= {"sanity","regression","master","datadriven"})
	public void teardown() {
		driver.quit();
	}
	
	public String randomString() {
		String generatedString = RandomStringUtils.randomAlphabetic(5);
		return generatedString;
	}
	
	public String randomNumber() {
		String generatedString = RandomStringUtils.randomNumeric(10);
		return generatedString;
		
	}
	
	public String randomAlphaNumeric() {
		String str = RandomStringUtils.randomAlphabetic(3);
		String num = RandomStringUtils.randomNumeric(3);
		return (str+"@"+num);
	}
	
	public String captureScreen(String tname) throws IOException {

		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
				
		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\" + tname + "_" + timeStamp + ".png";
		File targetFile=new File(targetFilePath);
		
		sourceFile.renameTo(targetFile);
			
		return targetFilePath;

	}
	

	
	
}









