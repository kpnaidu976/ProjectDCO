package bcg.DCO.testComponents;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class BaseTest {

    protected WebDriver driver;

    // Initialize driver with SSL bypass
    public WebDriver initializeDriver(String browserName) {
        if (browserName.equalsIgnoreCase("chrome")) {
            ChromeOptions options = new ChromeOptions();
            options.setAcceptInsecureCerts(true);
            options.addArguments("--ignore-certificate-errors");
            options.addArguments("--allow-insecure-localhost");
            driver = new ChromeDriver(options);
        } 
        else if (browserName.equalsIgnoreCase("firefox")) {
            FirefoxOptions options = new FirefoxOptions();
            options.setAcceptInsecureCerts(true);
            driver = new FirefoxDriver(options);
        }
        else if (browserName.equalsIgnoreCase("edge")) {
            EdgeOptions options = new EdgeOptions();
            options.setAcceptInsecureCerts(true);
            driver = new EdgeDriver(options);
        }
        
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        return driver;
    }

    // Method to bypass SSL warning page
    public void bypassSSLWarning() {
        try {
            // Try to click "Continue to site" if the page contains the proceed button
            if (driver.getPageSource().contains("proceed-button")) {
                driver.navigate().to("javascript:document.getElementById('proceed-button').click()");
                System.out.println("✅ SSL warning bypassed.");
            }
        } catch (Exception e) {
            System.out.println("ℹ No SSL warning appeared.");
        }
    }

    @BeforeMethod(alwaysRun = true)
    @Parameters({"browser"})
    public void launchApplication(@Optional("chrome") String browserName) {
        driver = initializeDriver(browserName);
        driver.get("http://18.208.113.128/login");
        bypassSSLWarning();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}


