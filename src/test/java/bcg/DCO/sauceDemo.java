package bcg.DCO;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class sauceDemo {
	
	@Test
	public void SampleTest() throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		
		// Print title & header
        System.out.println("Page title: " + driver.getTitle());
        String headerText = driver.findElement(By.className("title")).getText();
        System.out.println("Header: " + headerText);

        // Click on product
        WebElement product = driver.findElement(By.xpath("//div[text()='Sauce Labs Backpack']"));
        product.click();

        // Product details
        String productTitle = driver.findElement(By.className("inventory_details_name")).getText();
        String productPrice = driver.findElement(By.className("inventory_details_price")).getText();

        System.out.println("Product Title: " + productTitle);
        System.out.println("Product Price: " + productPrice);

        // Back and Logout
        driver.findElement(By.id("back-to-products")).click();
        driver.findElement(By.id("react-burger-menu-btn")).click();
        Thread.sleep(1000);
        driver.findElement(By.id("logout_sidebar_link")).click();

        driver.quit();
	}

}
