package testcases;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.apache.commons.lang3.RandomStringUtils;
import utilities.ConfigReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Testbase {

	  public WebDriver driver;
	    public ConfigReader config;
	    public static final Logger logger = LogManager.getLogger(Testbase.class);


	    @BeforeClass
	    public void setup() {
	    	 Logger logger = LogManager.getLogger(this.getClass());
	    	  logger.info("===== Starting Test Setup =====");
	    	 config = new ConfigReader();
	         driver = new ChromeDriver();
	        driver.manage().deleteAllCookies();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.get("https://sootra.nyxwolves.com/auth/login");
	        driver.manage().window().maximize();
	     // Fetching URL from config.properties
	        driver.get(config.getProperty("base.url"));
	        driver.manage().window().maximize();
	    }

	    @AfterClass
	    public void tearDown() {
	    	logger.info("===== Ending Test Execution =====");
	        driver.quit();
	    }

	    /*
	     *
	     * public String randomString() {
        return RandomStringUtils.randomAlphabetic(5);
    }

    public String randomNumber() {
        return RandomStringUtils.randomNumeric(10);
    }

    public String randomAlphaNumeric() {
        return RandomStringUtils.randomAlphabetic(3) + "@" + RandomStringUtils.randomNumeric(3);
    }

   */

	    public String randomString() {
	        String generatedString = RandomStringUtils.randomAlphabetic(5);
	        return generatedString;
	    }

	    public String randomNumber() {
	        String generatedNumber = RandomStringUtils.randomNumeric(10);
	        return generatedNumber;
	    }

	    public String randomAlphaNumeric() {
	        String generatedString = RandomStringUtils.randomAlphabetic(3);
	        String generatedNumber = RandomStringUtils.randomNumeric(3);
	        return (generatedString + "@" + generatedNumber);
	    }
	}


