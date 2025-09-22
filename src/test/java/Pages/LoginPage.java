package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;

	@FindBy(xpath = "//input[@placeholder='Email / Username']")
	WebElement usernameInput;

	@FindBy(xpath = "//input[@name='password']")
	WebElement passwordInput;

	@FindBy(xpath = "//button[text()='Log in']")
	WebElement loginButton;

	@FindBy(xpath = "//div[text()='How can I help today ?']") // visible only if login success
	WebElement loginSucess;
	@FindBy(xpath = "//p[text()='Email or Username is required' or text()='Password is required']")
	WebElement loginFailed;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void loginCred(String email, String pass) {
		usernameInput.clear();
		usernameInput.sendKeys(email);
		passwordInput.clear();
		passwordInput.sendKeys(pass);
		loginButton.click();
	}
	
	// ✅ Success check
    public boolean isLoginSuccessful() {
        try {
            return loginSucess.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // ✅ Failure check
    public boolean isLoginFailed() {
        try {
            return loginFailed.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // ✅ Get error message text
    public String getErrorMessage() {
        try {
            return loginFailed.getText();
        } catch (Exception e) {
            return "No error message displayed";
        }
    }

    // ✅ Get success message text (example: dashboard welcome)
    public String getSuccessMessage() {
        try {
            return loginSucess.getText(); // Or some welcome text
        } catch (Exception e) {
            return "No success message displayed";
        }
    }
}