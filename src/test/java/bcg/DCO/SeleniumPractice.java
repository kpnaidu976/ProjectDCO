package bcg.DCO;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class SeleniumPractice {
	@Test
	public void BasicTest() {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
		String Title = driver.getTitle();
		System.out.println(Title);
		driver.close();
	}
	
	

}
