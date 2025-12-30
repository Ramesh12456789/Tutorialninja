package factory;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.core.tools.picocli.CommandLine.Parameters;
import org.junit.BeforeClass;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

public class BaseClass {

    public static WebDriver driver;
    public Logger logger;
    public Properties p;

    @BeforeClass(groups = {"Sanity","Regression","Master"})
    @Parameters({"os", "browser"})
    public void setup(
            @Optional("Windows") String os,
            @Optional("chrome") String br) throws IOException {

        // Load properties
        p = new Properties();
        InputStream is = getClass().getClassLoader()
                .getResourceAsStream("config.properties");

        if (is == null) {
            throw new RuntimeException("config.properties not found");
        }
        p.load(is);

        logger = LogManager.getLogger(this.getClass());

        // ---------- REMOTE EXECUTION ----------
        if (p.getProperty("execution_env").equalsIgnoreCase("remote")) {

            DesiredCapabilities cap = new DesiredCapabilities();

            // OS
            if (os.equalsIgnoreCase("windows")) {
                cap.setPlatform(Platform.WIN11);
            } else if (os.equalsIgnoreCase("mac")) {
                cap.setPlatform(Platform.MAC);
            } else {
                throw new RuntimeException("Invalid OS: " + os);
            }

            // Browser
            switch (br.toLowerCase()) {
                case "chrome":
                    cap.setBrowserName("chrome");
                    break;
                case "edge":
                    cap.setBrowserName("MicrosoftEdge");
                    break;
                case "firefox":
                    cap.setBrowserName("firefox");
                    break;
                default:
                    throw new RuntimeException("Invalid browser: " + br);
            }

            driver = new RemoteWebDriver(
                    new URL("http://localhost:4444/wd/hub"), cap);
        }

        // ---------- LOCAL EXECUTION ----------
        else if (p.getProperty("execution_env").equalsIgnoreCase("local")) {

            switch (br.toLowerCase()) {
                case "chrome":
                    driver = new ChromeDriver();
                    break;
                case "edge":
                    driver = new EdgeDriver();
                    break;
                case "firefox":
                    driver = new FirefoxDriver();
                    break;
                default:
                    throw new RuntimeException("Invalid browser: " + br);
            }
        }

        logger.info("OS: " + os + " | Browser: " + br);

        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get(p.getProperty("appURL"));
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            logger.info("Closing browser");
            driver.quit();
        }
    }

    // ---------- Utilities ----------

    public static String captureScreen(String testName) {
        String timeStamp = new SimpleDateFormat("yyyyMMddHHmmss")
                .format(new Date());

        File source = ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.FILE);

        String targetPath = System.getProperty("user.dir")
                + "\\screenshots\\" + testName + "_" + timeStamp + ".png";

        try {
            FileUtils.copyFile(source, new File(targetPath));
        } catch (IOException e) {
            e.printStackTrace();
        }
        return targetPath;
    }

    public String randomString() {
        return RandomStringUtils.randomAlphabetic(5);
    }

    public String randomNumber() {
        return RandomStringUtils.randomNumeric(5);
    }

    public String randomAlphaNumeric() {
        return RandomStringUtils.randomAlphabetic(3) + "@"
                + RandomStringUtils.randomNumeric(3);
    }

	public static WebDriver intializeBrowser() {
		// TODO Auto-generated method stub
		return null;
	}

	public static Properties getProperties() {
		// TODO Auto-generated method stub
		return null;
	}

	
}
