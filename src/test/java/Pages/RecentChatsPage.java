package Pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RecentChatsPage {
	WebDriver driver;

//All Recent Chats Locators
	@FindBy(xpath = "//div[text()='Recents']//following::ul//li")
	List<WebElement> recentCht;

// Delete Btn
	@FindBy(xpath = "//button[text()='Delete']")
	WebElement deleteLoc;

// Rename Btn
	@FindBy(xpath = "//button[text()='Rename']")
	WebElement chatRenameLoc;

// Input field for renaming
	@FindBy(xpath = "//input[@id='thread-name']")
	WebElement renameInput;

// Confirm (Save) button for rename
	@FindBy(xpath = "//button[text()='Rename']")
	WebElement renameSaveBtn;

	public RecentChatsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

// Print all chat names
	public void printAllRecentChats() {
		for (WebElement chat : recentCht) {
			System.out.println("Recent chat: " + chat.getText());
		}
	}

// Reusable helper: clicks first chat and opens dropdown
	private WebElement openFirstChatAndMenu() {
		if (recentCht.isEmpty()) {
			throw new RuntimeException("No recent chats found!");
		}

		WebElement firstChat = recentCht.get(0);
		firstChat.click();
		System.out.println("Clicked chat: " + firstChat.getText());

		// Find 3‑dot icon within this row
		WebElement threeDotIcon = firstChat.findElement(By.xpath(".//div[contains(@class,'chat-dropdown')]"));

		new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.elementToBeClickable(threeDotIcon))
				.click();

		return firstChat;
	}

// ✅ Delete first chat
	public String deleteFirstChat() {
		WebElement firstChat = openFirstChatAndMenu();
		String chatName = firstChat.getText();

		// Select Delete
		new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.elementToBeClickable(deleteLoc))
				.click();

		// Confirm Delete popup
		new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.elementToBeClickable(deleteLoc))
				.click();

		System.out.println("Deleted chat: " + chatName);
		return chatName;
	}

// ✅ Rename first chat
	public String renameFirstChat(String newName) {
		WebElement firstChat = openFirstChatAndMenu();
		String oldName = firstChat.getText();

		// Click Rename option
		new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.elementToBeClickable(chatRenameLoc))
				.click();

		// Enter new name and save
		new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOf(renameInput)).clear();
		renameInput.sendKeys(newName);

		renameSaveBtn.click();

		System.out.println("Renamed chat: '" + oldName + "' → '" + newName + "'");
		return oldName;
	}
}
