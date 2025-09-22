package Pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ChatHistoryPage {
	WebDriver driver;

	@FindBy(xpath = "//span[text()='Search']")
	WebElement SearchLoc;

	// Recent Chat history Loc
	@FindBy(xpath = "//div[@class='group relative']//h3")
	List<WebElement> SearchHistoryLoc;

	@FindBy(xpath = "//input[@placeholder='Search chats...']")
	WebElement SearchInputLoc;

	// delete chat history
	@FindBy(xpath = "//button[@title='Delete chat']")
	List<WebElement> DeleteChatHisLoc;
	@FindBy(xpath = "//button[text()='Delete']")
	WebElement DltPopupLoc;

	public ChatHistoryPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// Navigate to left side Search menu
	public void Search() {
		SearchLoc.click();
	}

	// Recent Chat history
	public void ChatHistory() {
		// Fetch all chat names once (just the text, not WebElements)
		System.out.println("Total Chats Found: " + SearchHistoryLoc.size());

		// Store texts only → avoids stale & index issues
		List<String> chatNames = new java.util.ArrayList<>();
		for (WebElement chat : SearchHistoryLoc) {
			chatNames.add(chat.getText());
		}

		// Loop over names, not WebElements
		for (String chatText : chatNames) {
			System.out.println("🔍 Searching for: " + chatText);

			// Clear and enter search
			SearchInputLoc.clear();
			SearchInputLoc.sendKeys(chatText);

			try {
				new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(5))
						.until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfAllElementsLocatedBy(
								org.openqa.selenium.By.xpath("//div[@class='group relative']//h3")));
			} catch (Exception e) {
				System.out.println("⚠ No results visible for: " + chatText);
				continue;
			}

			// Get fresh results
			List<WebElement> results = driver
					.findElements(org.openqa.selenium.By.xpath("//div[@class='group relative']//h3"));

			System.out.println("Results for [" + chatText + "]:");
			for (WebElement result : results) {
				System.out.println(" → " + result.getText());
			}
			System.out.println("==================================");

			try {
				Thread.sleep(2000); // small pause
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}

	// Delete chat history
	public void DeleteChatHis() {
		System.out.println("total chats available for delete : " + DeleteChatHisLoc.size());
		
		 for (WebElement deleteButton : DeleteChatHisLoc) {

		 try {
	            // Find parent container of delete button
	            WebElement parent = deleteButton.findElement(org.openqa.selenium.By.xpath("./ancestor::div[@class='group relative']"));
	            
	            // Get the chat name inside that container
	            String chatName = parent.findElement(org.openqa.selenium.By.tagName("h3")).getText();

	            System.out.println("🗑️ Deleting chat: " + chatName);

	            // Click delete
	            deleteButton.click();

	            // Confirm popup
	            DltPopupLoc.click();

	            // Small wait for stability
	            Thread.sleep(1000);

	        } catch (Exception e) {
	            System.out.println("⚠ Failed to delete one chat: " + e.getMessage());
	        }
	    }
	}
}