/**
 * 
 */
package TestBase;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
//import org.apache.logging.log4j.core.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.apache.logging.log4j.LogManager;  // log4j
import org.apache.logging.log4j.Logger;


/**
 * 
 */
public class BaseClass {
	
public WebDriver driver;
public Logger logger;   // LOG4J	
	@BeforeClass (groups = {"Master","Regression"})
	@Parameters({"os","browser"})
	public void setup(String os, String br) {
		 
		logger = LogManager.getLogger(this.getClass());
		
		
//		if(p.getProperty("execution_env").equalsIgnoreCase("remote")) 
//		{
//			DesiredCapabilities capabilites = new DesiredCapabilities();        
//			if (os.equalsIgnoreCase("windows")) {
//				capabilites.setPlatform(Platform.WIN11);
//			}
//			
//			else if(os.equalsIgnoreCase("mac")) {
//				capabilites.setPlatform(Platform.WIN11);	
//			}
//			else {
//				System.out.println("no matching os");
//				return;
//			}
//			// browser
//			switch(br.toLowerCase()) {
//			case "chrome":capabilites.setBrowserName("chrome"); break;
//			}
//			
//			
//		}
		
		
		 switch(br.toLowerCase())
		 {
			 case "chrome": driver= new ChromeDriver(); break;
			 case "edge": driver= new  EdgeDriver(); break;
		 }
		
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
	}
//	
//	public String captureScreen(String tname) {
//		TakesScreenshot takeScreenshot = (TakesScreenshot)driver;
//		File sourceFile = takeScreenshot.getScreenshotAs(OutputType.FILE);
//		
//		String targetFilePath =System.getProperty("user.dir")+"\\screenshots\\";
//		File targetFile = new File (targetFilePath);
//		
//		sourceFile.renameTo(targetFile);
//		return targetFilePath;
//	}
	
	public String captureScreen(String tname) {
	    String timestamp = new java.text.SimpleDateFormat("yyyyMMddhhmmss").format(new java.util.Date());

	    TakesScreenshot takeScreenshot = (TakesScreenshot) driver; // make sure driver is initialized
	    File sourceFile = takeScreenshot.getScreenshotAs(OutputType.FILE);

	    String targetFilePath = System.getProperty("user.dir") + "\\screenshots\\" + tname + "_" + timestamp + ".png";
	    File targetFile = new File(targetFilePath);

	    try {
	        targetFile.getParentFile().mkdirs();
	        org.apache.commons.io.FileUtils.copyFile(sourceFile, targetFile);
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return targetFilePath; 
	} 

	
	@AfterClass
	public void tearDown() {
		driver.quit();
	}

}
