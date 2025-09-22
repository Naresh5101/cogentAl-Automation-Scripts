package Base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import Pages.LoginPage;

public class BaseTest {
	public WebDriver driver;

	@BeforeMethod
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://app.co-gent.ai/"); // replace with real host
		driver.manage().window().maximize();
		LoginPage login= new LoginPage(driver);
		login.loginCred("naresh@cogentai.com", "Code$2025");
	}

	@AfterMethod
	public void tearDown() {
		if (driver != null) { // ✅ Avoid NPE
			driver.quit();
		}
	}

}
