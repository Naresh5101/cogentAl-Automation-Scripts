package Pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class StartPage {
	WebDriver driver;

	// @FindBy(id="modelDropdown")
	// private WebElement modelDropdown;

	@FindBy(xpath = "//div[text()='How can I help today ?']")
	private WebElement promptBox;
	@FindBy(xpath = "//textarea[@aria-label='Chat input']")
	WebElement startChatBox;

	@FindBy(xpath = "//button[text()='Accept All Cookies']")
	private WebElement CookiesLoc;

	@FindBy(xpath = "//button[@type='submit']")
	private WebElement sendButton;

	// Visualize
	@FindBy(xpath = "//button[text()='Visualize']") //// button[normalize-space()='Visualize']
	WebElement VisualizeBtn;

	// Deep Research
	@FindBy(xpath = "//button[normalize-space()='Deep research']")
	WebElement DeepReaserchBtn;

	// Upload
	@FindBy(xpath = "//button[@type='button' and contains(@title,'Upload file(s)')]")
	WebElement uploadBtn;

	public StartPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void sendPrompt(String prompt) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement inputBox = wait.until(ExpectedConditions.elementToBeClickable(startChatBox));

		startChatBox.clear();
		startChatBox.sendKeys(prompt);
		sendButton.click();

	}

	public void cookies() {
		CookiesLoc.click();
	}

	// Visualize
	public void Visualize() {
		VisualizeBtn.click();
	}

	// Deep Research
	public void DeepResearch() {
		DeepReaserchBtn.click();
	}
	
	//UploadBtn
	public void uploadBtn() {
		uploadBtn.click();
	}

}